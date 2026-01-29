public class Cleaner {
    String name;
    int empNumber;
    String department;

    public Cleaner(String name, int empNumber, String department) {
        this.name = name;
        this.empNumber = empNumber;
        this.department = department;
    }

    public void work() {
        System.out.println("Cleaner " + name + " Emp#" + empNumber + " of " + department + " is sweeping.");
    }
}