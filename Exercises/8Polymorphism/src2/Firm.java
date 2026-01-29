
public class Firm {

    public static void main(String[] args) {

        Employee manager = new Manager();
        Employee developer = new Developer();
        Employee staff = new Staff();


        System.out.println("Paying employees...");
        manager.payday();
        developer.payday();
        staff.payday();


        System.out.println("\nVacation Options:");
        manager.vacationOptions();  // Manager gets vacation
        developer.vacationOptions();  // Developer gets vacation
        staff.vacationOptions();  // Staff gets vacation
    }
}
