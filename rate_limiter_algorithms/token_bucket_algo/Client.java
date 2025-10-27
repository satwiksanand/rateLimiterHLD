import java.util.List;

class Client {
    public static void send_request(List<Integer> allRequest, Server server) {
        int n = allRequest.size();
        for (int i = 0; i < n; ++i) {
            int val = allRequest.get(i);
            while (val-- > 0) {
                server.process_request("ind: " + i + " val: " + (val + 1));
            }
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("Client wait failed!");
            }
        }
    }
}
