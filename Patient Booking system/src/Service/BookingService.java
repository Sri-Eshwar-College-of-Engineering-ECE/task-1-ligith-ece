package Service;

import java.util.ArrayList;
import Model.Patient;

public class BookingService {

    private ArrayList<Patient> list = new ArrayList<>();

    public void addPatient(Patient p) {
        list.add(p);
        System.out.println("Appointment booked successfully!");
    }

    public void viewPatients() {
        if (list.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        for (Patient p : list) {
            p.display();
        }
    }

    public void searchPatient(String name) {
        boolean found = false;

        for (Patient p : list) {
            if (p.getName().equalsIgnoreCase(name)) {
                p.display();
                found = true;
            }
        }

        if (!found)
            System.out.println("Patient not found.");
    }

    public void cancelAppointment(String name) {
        boolean removed = list.removeIf(
                p -> p.getName().equalsIgnoreCase(name));

        if (removed)
            System.out.println("Appointment cancelled.");
        else
            System.out.println("Patient not found.");
    }
}
