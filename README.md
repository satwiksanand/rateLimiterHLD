# Designing a Rate Limiter

## Short Notes:->

A rate limiter is a system component used to control how frequently a user or client can perform certain actions within a given period. It’s commonly used in APIs and large-scale distributed systems to prevent abuse, manage load, and ensure fairness among users. The primary goal of a rate limiter is to maintain system stability by rejecting or delaying requests that exceed predefined limits.

When designing one, the first question is where to place it. A rate limiter can be implemented on the client side, within the server handling requests, or as a separate middleware component (such as an API gateway). Client-side implementations are unreliable because users can modify or bypass them. Server-side implementations are easy to integrate but may require each server to maintain its own state, which complicates scaling. The most robust design usually places the rate limiter at the gateway layer, where all requests pass through a centralized enforcement point.

Every rate limiter must answer a simple question for each request: should this request be allowed or not? To do this efficiently, it keeps track of recent request activity per client, often keyed by user ID, IP, or API key. Along with functional correctness, a good implementation must also ensure low latency, minimal CPU/memory overhead, and scalability when deployed across many servers.

There are several algorithms to achieve this, each with its own trade-offs. The simplest one is the Fixed Window Counter, which divides time into fixed intervals (say, every minute) and counts how many requests arrive during each. If the counter exceeds a threshold, subsequent requests are blocked. This approach is easy to implement but suffers from a “boundary problem”: a user can send a burst at the end of one window and immediately another at the start of the next, effectively doubling the allowed rate in a short period.

To handle that, the Sliding Window Log algorithm maintains a log of timestamps for all recent requests within the last time window. When a new request arrives, it removes timestamps older than the current window and checks how many remain. If the number is below the limit, the request is allowed. This gives perfect accuracy but can consume a lot of memory when the number of requests is large since every timestamp must be stored.

A more memory-efficient alternative is the Sliding Window Counter, which approximates the log method. Instead of tracking every request, it keeps counters for two adjacent time windows, the current and the previous one, and interpolates between them to estimate how many requests were made within the rolling period. This smooths out the boundary problem with less memory, though it’s still an approximation.

The Token Bucket algorithm is one of the most popular in production systems. It imagines each client having a bucket that fills with tokens at a steady rate. Each request consumes one token; if the bucket is empty, the request is rejected. This approach allows short bursts (as long as tokens are available) while enforcing an overall steady rate. It’s efficient and flexible, making it ideal for API gateways.

A related variant is the Leaky Bucket algorithm, which processes requests at a constant rate, letting them “leak” out of a bucket steadily. Incoming requests are queued, and if the queue overflows, new requests are dropped. This results in smoother traffic but can introduce delays when the queue is full.

In distributed systems, rate limiting becomes more complex. When multiple servers handle requests for the same client, coordinating shared state is critical. Using local counters on each host can lead to inaccurate limits, while using a centralized data store (like Redis) can become a bottleneck if not optimized. A common approach is to use Redis with atomic Lua scripts to ensure operations like incrementing counters or consuming tokens are done atomically. Systems can also shard users across servers so the same client always routes to the same machine, reducing coordination overhead. In large-scale setups, minor inaccuracies are often acceptable, for example, companies like Cloudflare tolerate small deviations in exchange for performance.

A production-ready rate limiter should also be observable. Monitoring metrics such as allowed vs. rejected requests, token availability, and latency overhead helps detect misconfigurations or abuse. It’s equally important to decide how the system behaves when the limiter itself fails. Many companies adopt a fail-open strategy, if the limiter is unavailable, they allow requests to pass through to avoid total service denial.

When choosing an algorithm, the right option depends on requirements. If simplicity matters most, a fixed window may suffice. For fairness and accuracy, sliding window methods work better. Token bucket is preferred when short bursts are acceptable, while leaky bucket ensures smooth traffic flow. Each algorithm represents a trade-off between precision, resource usage, and implementation complexity.

In short, a well-designed rate limiter is essential for protecting systems from overload and ensuring reliable, fair access to resources. Building one involves understanding request patterns, selecting the right algorithm, planning for distributed consistency, and implementing robust monitoring and failure strategies. It’s not just about limiting requests, it’s about maintaining system health under unpredictable and often hostile traffic patterns.

## Question to be asked before designing:->

- Is it going to be a client-side rate limiter or a server-side rate limiter?
- Based on what property should we throttle requests?
- What's the scale of the system?
- Is it going to be for a distributed environment?
- Do we need to inform the user about their request being throttled?

## Challenges faced in a distributed environment:->

#### Race Condition

When two threads compete with each other for some resource and the outcome depends on who wins, then the output becomes unpredictable, this is called race condition.

One of the most common ways to counter this is by using locks, basically make it so that the resource which the threads are competing for can be accessed by only one thread at a time, this ensures that we avoid race condition.

#### Synchronization issues

when the user count increases, one rate limiter might not be enough in that case it becomes super important to synchronize multiple rate limiter, basically if there are multiple rate limiter servers than each rate limiter server should know about the current status of a client, in order to do that we can make use a stateless systems and use an in-memory store for storing the data.
