package rate_limiter_algorithms.leaking_bucket_algo;

import java.util.List;

public class Client {
    public static void add_requests(List<Integer> allRequests, Server server){
        int n = allRequests.size();
        for(int ind = 1; ind <= n; ++ind){
            int val = allRequests.get(ind - 1);
            for(int req = 1; req <= val; ++req){
                server.add_requests("ind: " + ind + " req: " + req);
            }
            //take a 1 second break and then add requests again -> by the example it would give me around enough time to process 5 requests.
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                // TODO: handle exception
                System.out.println("failed to wait while adding requests!!!");
            }
        }
    }
}
