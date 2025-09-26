public class Technician {
    private String name;
    private String qualification;
    private String specialization;
    private int workExperience;

    public Technician(String name, String qualification, String specialization, int workExperience) {
        this.name = name;
        this.qualification = qualification;
        this.specialization = specialization;
        this.workExperience = workExperience;
    }

    public void inspectAttraction() {}
    public void repairAttraction() {}
    public void scheduleMaintenance() {}

    @Override
    public String toString() {
        return "Technician{" +
                "name='" + name + '\'' +
                ", qualification='" + qualification + '\'' +
                ", specialization='" + specialization + '\'' +
                ", workExperience=" + workExperience +
                '}';
    }
}
