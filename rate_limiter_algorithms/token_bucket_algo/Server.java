class Server {
    private final int BUCKET_CAPACITY;
    private final int REFILL_RATE;
    private int NUMBER_OF_TOKENS;

    Server(int capacity, int rate) {
        BUCKET_CAPACITY = capacity;
        REFILL_RATE = rate;
        NUMBER_OF_TOKENS = 0;
    }

    public void start_server() {
        Thread refillThread = new Thread(() -> {
            while (true) {
                synchronized (this) {
                    NUMBER_OF_TOKENS = Math.min(BUCKET_CAPACITY, NUMBER_OF_TOKENS + REFILL_RATE);
                }
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        refillThread.setDaemon(true); // stops when main thread ends
        refillThread.start();
    }

    public synchronized void process_request(String id) {
        if (NUMBER_OF_TOKENS >= 1) {
            System.out.println("Request " + id + " processed. Tokens left: " + (NUMBER_OF_TOKENS - 1));
            NUMBER_OF_TOKENS -= 1;
        } else {
            System.out.println("Request " + id + " rejected. Tokens left: " + NUMBER_OF_TOKENS);
        }
    }
}
