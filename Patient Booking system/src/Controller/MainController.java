package Controller;

import java.util.Scanner;
import Model.Patient;
import Model.Doctor;
import Service.BookingService;

public class MainController {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookingService service = new BookingService();
        int choice;

        do {
            System.out.println("\n=== HEALTHCARE BOOKING SYSTEM ===");
            System.out.println("1. Book Appointment");
            System.out.println("2. View Appointments");
            System.out.println("3. Search Patient");
            System.out.println("4. Cancel Appointment");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Problem: ");
                    String problem = sc.nextLine();

                    // Doctor selection
                    System.out.println("Select Doctor:");
                    for (int i = 0; i < Doctor.doctors.length; i++) {
                        System.out.println((i + 1) + ". " +
                                Doctor.doctors[i]);
                    }

                    int docChoice = sc.nextInt();
                    sc.nextLine();
                    String doctor =
                            Doctor.doctors[docChoice - 1];

                    System.out.print("Appointment Date: ");
                    String date = sc.nextLine();

                    System.out.print("Time Slot: ");
                    String slot = sc.nextLine();

                    Patient p = new Patient(
                            name, age, problem,
                            doctor, date, slot);

                    service.addPatient(p);
                    break;

                case 2:
                    service.viewPatients();
                    break;

                case 3:
                    System.out.print("Enter name to search: ");
                    service.searchPatient(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter patient name to cancel: ");
                    service.cancelAppointment(sc.nextLine());
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }
}
