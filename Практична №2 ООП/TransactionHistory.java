public class TransactionHistory {
    private int purchaseID;
    private int ticketID;
    private String purchaseDate;
    private double amount;

    public TransactionHistory(int purchaseID, int ticketID, String purchaseDate, double amount) {
        this.purchaseID = purchaseID;
        this.ticketID = ticketID;
        this.purchaseDate = purchaseDate;
        this.amount = amount;
    }

    public void addPurchase(int ticketID, double amount) {}
    public void generateReport(String period) {}

    @Override
    public String toString() {
        return "TransactionHistory{" +
                "purchaseID=" + purchaseID +
                ", ticketID=" + ticketID +
                ", purchaseDate='" + purchaseDate + '\'' +
                ", amount=" + amount +
                '}';
    }
}
