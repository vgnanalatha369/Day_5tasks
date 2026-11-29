public class Doctor extends Person {

    private String specialization;
    private double consultationFee;

    // Constructor
    public Doctor(String name, int age,
                  String specialization, double consultationFee) {

        super(name, age);

        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    // Getters
    public String getSpecialization() {
        return specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    // Setters
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    // Method Overriding
    @Override
    public void displayDetails() {

        System.out.println("Doctor Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: " + consultationFee);
    }
}