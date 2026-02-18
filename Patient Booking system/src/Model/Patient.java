package Model;

public class Patient {

    private String name;
    private int age;
    private String problem;
    private String doctor;
    private String date;
    private String timeSlot;

    public Patient(String name, int age, String problem,
                   String doctor, String date, String timeSlot) {
        this.name = name;
        this.age = age;
        this.problem = problem;
        this.doctor = doctor;
        this.date = date;
        this.timeSlot = timeSlot;
    }

    public String getName() {
        return name;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Problem: " + problem);
        System.out.println("Doctor: " + doctor);
        System.out.println("Date: " + date);
        System.out.println("Time Slot: " + timeSlot);
        System.out.println("---------------------------");
    }
}
