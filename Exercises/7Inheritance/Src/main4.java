public class main4 {
    public static void main(String[] args) {

        Doctor doctor = new Doctor("Dr. Smith", 101, "Cardiology");
        Nurse nurse = new Nurse("Nurse Linda", 102, 15);
        Receptionist receptionist = new Receptionist("Sara", 103);
        Cleaner cleaner = new Cleaner("James", 104, "Emergency Room");


        doctor.work();
        nurse.work();
        receptionist.work();
        cleaner.work();
    }
}