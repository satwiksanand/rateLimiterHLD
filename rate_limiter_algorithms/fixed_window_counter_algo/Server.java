package rate_limiter_algorithms.fixed_window_counter_algo;

public class Server {
    private int MAX_REQUESTS;
    private int WINDOW_SIZE;
    private long window_start;
    private int request_counter;

    Server(int max_requests, int window_size){
        this.MAX_REQUESTS = max_requests;
        this.WINDOW_SIZE = window_size;
        this.request_counter = 0;
        this.window_start = System.currentTimeMillis();
    }

    public synchronized boolean allow_request(){
        long now = System.currentTimeMillis();
        if(now - this.window_start < this.WINDOW_SIZE){
            if(this.request_counter < this.MAX_REQUESTS){
                this.request_counter += 1;
                return true;
            }
            else{
                return false;
            }
        }
        else{
            this.window_start = now;
            this.request_counter = 1;
            return true;
        }
    }
}
