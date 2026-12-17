import java.util.Queue;
import java.util.LinkedList;

public class AppointmentQueue {

    Queue<Appointment> appointments = new LinkedList<>();

    // Add Appointment
    public void addAppointment(Appointment appointment) {

        appointments.add(appointment);

        System.out.println("Appointment Added Successfully!");
    }

    // View Appointments
    public void viewAppointments() {

        if (appointments.isEmpty()) {

            System.out.println("No Appointments Available!");

        } else {

            System.out.println("\n===== APPOINTMENT WAITING LIST =====");

            for (Appointment a : appointments) {

                a.displayAppointment();
                System.out.println("----------------------");
            }
        }
    }

    // Serve Next Customer (FIFO). Returns the served appointment, or null if the queue is empty.
    public Appointment serveNextCustomer() {

        if (appointments.isEmpty()) {

            System.out.println("No Appointments in Queue!");
            return null;
        }

        Appointment a = appointments.remove();

        System.out.println("\nCustomer Served Successfully!");
        a.displayAppointment();

        return a;
    }

    // Used by Undo: remove one specific appointment from the queue
    public boolean removeAppointment(Appointment appointment) {
        return appointments.remove(appointment);
    }

    // Used to stop duplicate appointment IDs
    public boolean exists(int appointmentId) {
        for (Appointment a : appointments) {
            if (a.appointmentId == appointmentId) return true;
        }
        return false;
    }

    // Used to stop deleting a customer who is still waiting
    public boolean hasCustomer(int customerId) {
        for (Appointment a : appointments) {
            if (a.customerId == customerId) return true;
        }
        return false;
    }
}