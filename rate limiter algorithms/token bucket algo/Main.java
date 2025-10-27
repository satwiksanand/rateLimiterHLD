import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> allRequest = List.of(2, 6, 3, 8, 4, 9, 1, 2, 5, 6);
        Server server = new Server(5, 5);
        server.start_server();
        Client.send_request(allRequest, server);
    }
}
