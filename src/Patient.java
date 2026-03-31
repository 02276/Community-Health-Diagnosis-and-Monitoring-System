public class Patient {
    String name;
    int age;
    String gender;

    public Patient(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public static void main(String[] args) {

        // Creating a patient object
        Patient p = new Patient("Kojo Asante", 56, "Male");

        // Displaying the details
        System.out.println("Patient Information");
        System.out.println("-------------------");
        System.out.println("Name: " + p.name);
        System.out.println("Age: " + p.age);
        System.out.println("Gender: " + p.gender);
    }
}