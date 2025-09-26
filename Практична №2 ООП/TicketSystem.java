public class TicketSystem {
    private String ticketDatabase;
    private String salesStatistics;

    public TicketSystem(String ticketDatabase, String salesStatistics) {
        this.ticketDatabase = ticketDatabase;
        this.salesStatistics = salesStatistics;
    }

    public void sellTicket() {}
    public void checkTicket() {}
    public void generateReport() {}

    @Override
    public String toString() {
        return "TicketSystem{" +
                "ticketDatabase='" + ticketDatabase + '\'' +
                ", salesStatistics='" + salesStatistics + '\'' +
                '}';
    }
}
