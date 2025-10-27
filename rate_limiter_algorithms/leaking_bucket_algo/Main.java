package rate_limiter_algorithms.leaking_bucket_algo;

import java.util.List;

public class Main {
    public static void main(String[] args){
        List<Integer> allRequests = List.of(1, 2, 3, 4, 5, 6, 7, 3, 2, 1);
        Server server = new Server(5);
        server.start_server();
        Client.add_requests(allRequests, server);
    }
}
