public class Appointment {

    int appointmentId;
    int customerId;
    String customerName;
    String serviceName;
    double price;

    public Appointment(int appointmentId, int customerId, String customerName,
                       String serviceName, double price) {
        this.appointmentId = appointmentId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.serviceName = serviceName;
        this.price = price;
    }

    public void displayAppointment() {
        System.out.println("Appointment ID : " + appointmentId);
        System.out.println("Customer ID    : " + customerId);
        System.out.println("Customer Name  : " + customerName);
        System.out.println("Service        : " + serviceName);
        System.out.println("Price          : Rs. " + price);
    }
}