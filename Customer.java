public class Customer {

    int customerId;
    String customerName;
    String phoneNumber;

    public Customer(int id, String name, String phone) {

        customerId = id;
        customerName = name;
        phoneNumber = phone;

    }

    public void displayCustomer() {

        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Phone Number: " + phoneNumber);

    }
}
