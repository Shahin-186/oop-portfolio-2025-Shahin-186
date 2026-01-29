public class Receptionist {
    String name;
    int empNumber;

    public Receptionist(String name, int empNumber) {
        this.name = name;
        this.empNumber = empNumber;
    }

    public void work() {
        System.out.println("Receptionist " + name + " Emp#" + empNumber + " is answering calls.");
    }
}