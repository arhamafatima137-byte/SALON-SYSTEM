/** One completed service. Stored as node data in the custom Linked List. */
public class ServiceRecord {

    int customerId;
    String customerName;
    String serviceName;
    double price;
    String dateTime;

    public ServiceRecord(int customerId, String customerName, String serviceName,
                         double price, String dateTime) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.serviceName = serviceName;
        this.price = price;
        this.dateTime = dateTime;
    }

    public void displayRecord() {
        System.out.println("Customer : " + customerName + " (ID " + customerId + ")");
        System.out.println("Service  : " + serviceName);
        System.out.println("Bill     : Rs. " + price);
        System.out.println("Date     : " + dateTime);
    }
}