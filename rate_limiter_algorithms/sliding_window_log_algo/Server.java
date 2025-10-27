package rate_limiter_algorithms.sliding_window_log_algo;

import java.util.Deque;
import java.util.LinkedList;

public class Server {
    private Deque<Long> logs;
    private int MAX_REQUESTS;
    private long WINDOW_SIZE;

    Server(int max_requests, long size){
        this.MAX_REQUESTS = max_requests;
        this.logs = new LinkedList<Long>();
        this.WINDOW_SIZE = size;
    }

    public synchronized boolean offer(){
        //there are actaully two variants for this, in one you just log the request that were accepted, and in the other you keep a log of all the requests.
        long now = System.currentTimeMillis();
        while(!logs.isEmpty() && now - logs.peekFirst() > this.WINDOW_SIZE){
            logs.removeFirst();
        }
        if(logs.size() < this.MAX_REQUESTS){
            logs.addLast(now);
            return true;
        }
        return false;
    }
}
