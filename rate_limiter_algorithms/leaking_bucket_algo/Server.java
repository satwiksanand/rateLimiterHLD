package rate_limiter_algorithms.leaking_bucket_algo;

import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

public class Server{
    private Queue<String> allRequests;
    private int MAX_REQUESTS;
    Server(int val){
        this.MAX_REQUESTS = val;
        this.allRequests = new LinkedBlockingQueue<>();
    }

    public void add_requests(String id){
        if(allRequests.size() < this.MAX_REQUESTS){
            allRequests.add(id);
        }
    }

    public void start_server(){
        Thread processRequests = new Thread(() -> {
            while(true){
                if(!allRequests.isEmpty()){
                    System.out.println("Request processed: " + allRequests.poll());
                }
                try {
                    Thread.sleep(200);
                } catch (Exception e) {
                    // TODO: handle exception
                    System.out.println("failed to wait!!!");
                }
            }
        });

        processRequests.setDaemon(true);
        processRequests.start();
    }
}