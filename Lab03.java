public class Lab03 {
    public static void main(String[] args) {
        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");

        System.out.println("Patient ID: " + patient.getId());
        System.out.println("Patient Name: " + patient.getName());
        System.out.println("Birth Year: " + patient.getBirthYear());
        System.out.println("Height (cm): " + patient.getHeight());
        System.out.println("Weight (kg): " + patient.getWeight());
        System.out.println("Blood Group: " + patient.getBloodGroup());
        System.out.println("Phone Number: " + patient.getPhoneNumber());
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());
    }
}