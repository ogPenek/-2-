public class Attraction {
    private String name;
    private String type;
    private int capacity;
    private String status;
    private double ticketPrice;

    public Attraction(String name, String type, int capacity, String status, double ticketPrice) {
        this.name = name;
        this.type = type;
        this.capacity = capacity;
        this.status = status;
        this.ticketPrice = ticketPrice;
    }

    public void start() {}
    public void stop() {}
    public void checkSafety() {}

    @Override
    public String toString() {
        return "Attraction{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", capacity=" + capacity +
                ", status='" + status + '\'' +
                ", ticketPrice=" + ticketPrice +
                '}';
    }
}
