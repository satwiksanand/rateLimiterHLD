package rate_limiter_algorithms.sliding_window_log_algo;

public class Client {
    public static void main(String[] args){
        Server server = new Server(5, 1000);
        for(int i = 0; i < 20; ++i){
            boolean res = server.offer();
            System.out.println("req: " + i + (res ? " succeeded!!!" : " failed!!!"));
            try {
                Thread.sleep(150);
            } catch (Exception e) {
                // TODO: handle exception
                System.out.println("failed to wait!!!");
            }
        }
    }
}
