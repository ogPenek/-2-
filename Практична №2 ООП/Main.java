public class Main {
    public static void main(String[] args) {
        Visitor visitor = new Visitor("Іван", 25);
        Attraction attraction = new Attraction("Американські гірки", "екстремальний", 20, "працює", 150.0);
        Operator operator = new Operator("Петро", 5, "Американські гірки");
        Technician technician = new Technician("Олег", "вища", "механік", 10);
        TransactionHistory transaction = new TransactionHistory(1, 101, "2025-09-13", 150.0);
        WorkSchedule schedule = new WorkSchedule(201, "Пн-Ср-Пт", "09:00-18:00");
        TicketSystem ticketSystem = new TicketSystem("DB1", "Stats1");

        System.out.println(visitor);
        System.out.println(attraction);
        System.out.println(operator);
        System.out.println(technician);
        System.out.println(transaction);
        System.out.println(schedule);
        System.out.println(ticketSystem);
    }
}
