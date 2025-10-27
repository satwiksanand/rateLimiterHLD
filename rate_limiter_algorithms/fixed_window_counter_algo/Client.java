package rate_limiter_algorithms.fixed_window_counter_algo;

public class Client {
    public static void main(String[] args){
        Server server = new Server(5, 1000);
        for(int i = 1; i <= 20; ++i){
            boolean curr = server.allow_request();
            System.out.println(curr ? "req: " + i + " allowed!!!" : "req: " + i + " failed!!!");
            try {
                Thread.sleep(150);
            } catch (Exception e) {
                System.out.println("thread is not sleeping anymore baby!!!");
            }
        }
    }
}
