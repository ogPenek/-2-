public class WorkSchedule {
    private int employeeID;
    private String workDays;
    private String shiftTime;

    public WorkSchedule(int employeeID, String workDays, String shiftTime) {
        this.employeeID = employeeID;
        this.workDays = workDays;
        this.shiftTime = shiftTime;
    }

    public void assignShift(int employeeID, String day, String time) {}
    public void getScheduleForEmployee(int employeeID) {}
    public void updateSchedule() {}

    @Override
    public String toString() {
        return "WorkSchedule{" +
                "employeeID=" + employeeID +
                ", workDays='" + workDays + '\'' +
                ", shiftTime='" + shiftTime + '\'' +
                '}';
    }
}
