public class Visitor {
    private String name;
    private int age;

    public Visitor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void buyTicket() {}
    public void enterAttraction() {}
    public void leaveAttraction() {}

    @Override
    public String toString() {
        return "Visitor{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
