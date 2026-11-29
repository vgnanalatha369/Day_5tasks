public class Main {

    public static void main(String[] args) {

        PatientDAO dao = new PatientDAO();

        // Creating Patient objects
        Patient p1 = new Patient(
            101, "Ravi", 25, "Fever", "Dr. Kumar", 500
        );

        Patient p2 = new Patient(
            102, "Priya", 30, "Diabetes", "Dr. Ramesh", 800
        );

        Patient p3 = new Patient(
            103, "Arun", 40, "Headache", "Dr. Kumar", 400
        );

        // 1. REGISTER PATIENTS
        dao.registerPatient(p1);
        dao.registerPatient(p2);
        dao.registerPatient(p3);

        // 2. DISPLAY ALL PATIENTS
        dao.displayPatients();

        // 3. SEARCH PATIENT
        dao.searchPatient(101);

        // 4. UPDATE DOCTOR ASSIGNMENT
        dao.updateDoctor(101, "Dr. Suresh");

        // Display updated patient
        dao.searchPatient(101);

        // 5. DELETE PATIENT
        dao.deletePatient(103);

        // Display remaining patients
        System.out.println("\nAfter Deletion:");

        dao.displayPatients();

        // Demonstrating Method Overriding
        Person person1 = new Patient(
            104, "John", 28, "Cold", "Dr. Kumar", 300
        );

        Person person2 = new Doctor(
            "Dr. Ramesh", 45, "Cardiologist", 1000
        );

        System.out.println("\nPerson Details:");

        person1.displayDetails();

        System.out.println();

        person2.displayDetails();
    }
}