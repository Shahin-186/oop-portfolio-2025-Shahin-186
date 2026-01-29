public class Doctor {
    String name;
    int empNumber;
    String specialism;

    public Doctor(String name, int empNumber, String specialism) {
        this.name = name;
        this.empNumber = empNumber;
        this.specialism = specialism;
    }

    public void work() {
        System.out.println("Doctor " + name + " Emp#" + empNumber + " specializes in " + specialism);
    }
}
