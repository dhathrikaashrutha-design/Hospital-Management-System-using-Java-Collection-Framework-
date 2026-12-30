import java.util.*;

class Patient {
    int id;
    String name;
    int age;
    String disease;

    Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
        System.out.println("----------------------");
    }
}

class Doctor {
    int id;
    String name;
    String specialization;

    Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    void display() {
        System.out.println("Doctor ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("----------------------");
    }
}

public class HospitalManagementSystem {
    static ArrayList<Patient> patients = new ArrayList<>();
    static HashMap<Integer, Patient> patientMap = new HashMap<>();
    static HashSet<Integer> patientIds = new HashSet<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addPatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (patientIds.contains(id)) {
            System.out.println("Patient ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        Patient p = new Patient(id, name, age, disease);
        patients.add(p);
        patientMap.put(id, p);
        patientIds.add(id);

        System.out.println("Patient added successfully!");
    }

    static void displayPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patient records found.");
            return;
        }
        for (Patient p : patients) {
            p.display();
        }
    }

    static void searchPatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        Patient p = patientMap.get(id);

        if (p != null) {
            System.out.println("Patient Found:");
            p.display();
        } else {
            System.out.println("Patient not found!");
        }
    }

    static void updatePatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Patient p = patientMap.get(id);
        if (p != null) {
            System.out.print("Enter New Name: ");
            p.name = sc.nextLine();

            System.out.print("Enter New Age: ");
            p.age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Disease: ");
            p.disease = sc.nextLine();

            System.out.println("Patient updated successfully!");
        } else {
            System.out.println("Patient not found!");
        }
    }

    static void deletePatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        Patient p = patientMap.remove(id);
        if (p != null) {
            patients.remove(p);
            patientIds.remove(id);
            System.out.println("Patient deleted successfully!");
        } else {
            System.out.println("Patient not found!");
        }
    }

    static void addDoctor() {
        System.out.print("Enter Doctor ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Doctor d : doctors) {
            if (d.id == id) {
                System.out.println("Doctor ID already exists!");
                return;
            }
        }

        System.out.print("Enter Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        doctors.add(new Doctor(id, name, specialization));
        System.out.println("Doctor added successfully!");
    }

    static void displayDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No doctor records found.");
            return;
        }
        for (Doctor d : doctors) {
            d.display();
        }
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Display Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Patient");
            System.out.println("5. Delete Patient");
            System.out.println("6. Add Doctor");
            System.out.println("7. Display Doctors");
            System.out.println("8. Exit");
            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    displayPatients();
                    break;
                case 3:
                    searchPatient();
                    break;
                case 4:
                    updatePatient();
                    break;
                case 5:
                    deletePatient();
                    break;
                case 6:
                    addDoctor();
                    break;
                case 7:
                    displayDoctors();
                    break;
                case 8:
                    System.out.println("Thank you for using Hospital Management System!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 8);

        sc.close();
    }
}
