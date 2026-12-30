import java.util.*;

class Patient {
    int id;
    String name;
    int age;
    String disease;
    String doctor;

    Patient(int id, String name, int age,
            String disease, String doctor) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.doctor = doctor;
    }

    void display() {
        System.out.println("\nPatient ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
        System.out.println("Doctor: " + doctor);
    }
}

public class HospitalManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Patient> patients = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n1.Register Patient");
            System.out.println("2.View Patients");
            System.out.println("3.Search Patient");
            System.out.println("4.Exit");

            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    boolean exists = false;
                    for (Patient p : patients) {
                        if (p.id == id) exists = true;
                    }

                    if (exists) {
                        System.out.println("Patient ID already exists!");
                        break;
                    }

                    System.out.print("Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    if (age <= 0) {
                        System.out.println("Invalid age!");
                        break;
                    }

                    System.out.print("Disease: ");
                    String disease = sc.nextLine();

                    System.out.print("Doctor Name: ");
                    String doctor = sc.nextLine();

                    patients.add(new Patient(
                        id, name, age, disease, doctor
                    ));

                    System.out.println("Patient registered!");
                    break;

                case 2:
                    for (Patient p : patients) {
                        p.display();
                    }
                    break;

                case 3:
                    System.out.print("Enter patient ID: ");
                    int search = sc.nextInt();

                    boolean found = false;

                    for (Patient p : patients) {
                        if (p.id == search) {
                            p.display();
                            found = true;
                            break;
                        }
                    }

                    if (!found) System.out.println("Patient not found!");
                    break;

                case 4:
                    System.out.println("Hospital system closed.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
