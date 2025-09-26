public class Operator {
    private String name;
    private int experience;
    private String assignedAttraction;

    public Operator(String name, int experience, String assignedAttraction) {
        this.name = name;
        this.experience = experience;
        this.assignedAttraction = assignedAttraction;
    }

    public void launchAttraction() {}
    public void stopAttraction() {}
    public void instructVisitor() {}

    @Override
    public String toString() {
        return "Operator{" +
                "name='" + name + '\'' +
                ", experience=" + experience +
                ", assignedAttraction='" + assignedAttraction + '\'' +
                '}';
    }
}
