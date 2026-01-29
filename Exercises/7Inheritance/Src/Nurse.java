public class Nurse {
    String name;
    int empNumber;
    int patients;

    public Nurse(String name, int empNumber, int patients) {
        this.name = name;
        this.empNumber = empNumber;
        this.patients = patients;
    }

    public void work() {
        System.out.println("Nurse " + name + " Emp#" + empNumber + " has " + patients + " patients.");
    }
}