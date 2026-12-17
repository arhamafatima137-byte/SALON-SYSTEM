import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<Customer> customers = new ArrayList<>();                     // ArrayList
        ArrayList<Service> services = new ArrayList<>();                       // ArrayList
        AppointmentQueue appointmentQueue = new AppointmentQueue();            // Queue (FIFO)
        CustomStack<UndoAction> undoStack = new CustomStack<>();               // Stack (LIFO)
        CustomLinkedList<ServiceRecord> serviceHistory = new CustomLinkedList<>(); // Linked List

        int choice = 0;

        do {

            printMenu();
            choice = readInt("\nEnter your choice: ");

            switch (choice) {

                // ADD CUSTOMER
                case 1: {

                    int id = readInt("Enter Customer ID: ");

                    if (findCustomer(customers, id) != null) {
                        System.out.println("Customer ID Already Exists!");
                        break;
                    }

                    String name = readText("Enter Customer Name: ");
                    String phone = readPhone("Enter Phone Number: ");

                    Customer c = new Customer(id, name, phone);
                    customers.add(c);
                    undoStack.push(UndoAction.addCustomer(c));

                    System.out.println("Customer Added Successfully!");

                    break;
                }

                // SEARCH CUSTOMER (Linear Search by ID or Name)
                case 2: {

                    System.out.println("1. Search by ID");
                    System.out.println("2. Search by Name");
                    int type = readInt("Choose: ");

                    if (type == 1) {

                        int searchId = readInt("Enter Customer ID to Search: ");
                        Customer found = findCustomer(customers, searchId);

                        if (found == null) {
                            System.out.println("Customer Not Found!");
                        } else {
                            System.out.println("Customer Found!");
                            found.displayCustomer();
                        }

                    } else if (type == 2) {

                        String searchName = readText("Enter Name to Search: ");
                        ArrayList<Customer> matches = searchByName(customers, searchName);

                        if (matches.isEmpty()) {
                            System.out.println("Customer Not Found!");
                        } else {
                            System.out.println(matches.size() + " Customer(s) Found!");
                            for (Customer m : matches) {
                                m.displayCustomer();
                                System.out.println("------------------");
                            }
                        }

                    } else {
                        System.out.println("Invalid Choice!");
                    }

                    break;
                }

                // VIEW CUSTOMERS
                case 3: {

                    if (customers.isEmpty()) {
                        System.out.println("No Customers Available!");
                    } else {

                        System.out.println("\n===== ALL CUSTOMERS =====");

                        for (Customer c : customers) {
                            c.displayCustomer();
                            System.out.println("------------------");
                        }
                    }

                    break;
                }

                // UPDATE CUSTOMER
                case 4: {

                    int updateId = readInt("Enter Customer ID to Update: ");
                    Customer c = findCustomer(customers, updateId);

                    if (c == null) {
                        System.out.println("Customer Not Found!");
                        break;
                    }

                    String newName = readText("Enter New Name: ");
                    String newPhone = readPhone("Enter New Phone Number: ");

                    // remember the old values so Undo can restore them
                    undoStack.push(UndoAction.updateCustomer(
                            new Customer(c.customerId, c.customerName, c.phoneNumber)));

                    c.customerName = newName;
                    c.phoneNumber = newPhone;

                    System.out.println("Customer Updated Successfully!");

                    break;
                }

                // DELETE CUSTOMER
                case 5: {

                    int deleteId = readInt("Enter Customer ID to Delete: ");
                    int index = indexOfCustomer(customers, deleteId);

                    if (index < 0) {
                        System.out.println("Customer Not Found!");
                        break;
                    }

                    if (appointmentQueue.hasCustomer(deleteId)) {
                        System.out.println("This customer has a pending appointment. Serve it first.");
                        break;
                    }

                    Customer removed = customers.remove(index);
                    undoStack.push(UndoAction.deleteCustomer(removed, index));

                    System.out.println("Customer Deleted Successfully!");

                    break;
                }

                // ADD SERVICE
                case 6: {

                    int serviceId = readInt("Enter Service ID: ");

                    if (findService(services, serviceId) != null) {
                        System.out.println("Service ID Already Exists!");
                        break;
                    }

                    String serviceName = readText("Enter Service Name: ");
                    double price = readPrice("Enter Service Price: ");

                    services.add(new Service(serviceId, serviceName, price));

                    System.out.println("Service Added Successfully!");

                    break;
                }

                // VIEW SERVICES
                case 7: {

                    if (services.isEmpty()) {
                        System.out.println("No Services Available!");
                    } else {

                        System.out.println("\n===== ALL SALON SERVICES =====");

                        for (Service s : services) {
                            s.displayService();
                        }
                    }

                    break;
                }

                // UPDATE SERVICE
                case 8: {

                    int updateId = readInt("Enter Service ID to Update: ");
                    Service s = findService(services, updateId);

                    if (s == null) {
                        System.out.println("Service Not Found!");
                        break;
                    }

                    s.serviceName = readText("Enter New Service Name: ");
                    s.price = readPrice("Enter New Price: ");

                    System.out.println("Service Updated Successfully!");

                    break;
                }

                // DELETE SERVICE
                case 9: {

                    int deleteId = readInt("Enter Service ID to Delete: ");
                    boolean deleted = false;

                    for (int i = 0; i < services.size(); i++) {

                        if (services.get(i).serviceId == deleteId) {

                            services.remove(i);
                            System.out.println("Service Deleted Successfully!");
                            deleted = true;
                            break;
                        }
                    }

                    if (!deleted) {
                        System.out.println("Service Not Found!");
                    }

                    break;
                }

                // ADD APPOINTMENT
                case 10: {

                    int appointmentId = readInt("Enter Appointment ID: ");

                    if (appointmentQueue.exists(appointmentId)) {
                        System.out.println("Appointment ID Already Exists!");
                        break;
                    }

                    int customerId = readInt("Enter Customer ID: ");
                    Customer selectedCustomer = findCustomer(customers, customerId);

                    if (selectedCustomer == null) {
                        System.out.println("Customer Not Found!");
                        break;
                    }

                    int selectedServiceId = readInt("Enter Service ID: ");
                    Service selectedService = findService(services, selectedServiceId);

                    if (selectedService == null) {
                        System.out.println("Service Not Found!");
                        break;
                    }

                    Appointment appointment = new Appointment(
                            appointmentId,
                            selectedCustomer.customerId,
                            selectedCustomer.customerName,
                            selectedService.serviceName,
                            selectedService.price
                    );

                    appointmentQueue.addAppointment(appointment);
                    undoStack.push(UndoAction.bookAppointment(appointment));

                    break;
                }

                // VIEW APPOINTMENTS
                case 11: {

                    appointmentQueue.viewAppointments();

                    break;
                }

                // SERVE NEXT CUSTOMER + BILL
                case 12: {

                    Appointment served = appointmentQueue.serveNextCustomer();

                    if (served != null) {

                        String now = LocalDateTime.now()
                                .format(DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a"));

                        serviceHistory.addLast(new ServiceRecord(served.customerId,
                                served.customerName, served.serviceName, served.price, now));

                        System.out.println("\n========== BILL ==========");
                        System.out.println("Customer : " + served.customerName);
                        System.out.println("Service  : " + served.serviceName);
                        System.out.println("TOTAL    : Rs. " + served.price);
                        System.out.println("==========================");
                    }

                    break;
                }

                // VIEW SERVICE HISTORY (Linked List traversal)
                case 13: {

                    if (serviceHistory.isEmpty()) {
                        System.out.println("No Service History Available!");
                        break;
                    }

                    System.out.println("\n===== SERVICE HISTORY =====");

                    int number = 1;
                    double revenue = 0;

                    for (ServiceRecord r : serviceHistory) {
                        System.out.println("Record #" + number++);
                        r.displayRecord();
                        System.out.println("------------------");
                        revenue += r.price;
                    }

                    System.out.println("Total Revenue: Rs. " + revenue);

                    break;
                }

                // DELETE SERVICE HISTORY RECORD (Linked List node deletion)
                case 14: {

                    if (serviceHistory.isEmpty()) {
                        System.out.println("No Service History Available!");
                        break;
                    }

                    int position = readInt("Enter record number to delete (1-" + serviceHistory.size() + "): ");

                    if (position < 1 || position > serviceHistory.size()) {
                        System.out.println("Invalid Record Number!");
                    } else {
                        serviceHistory.removeAt(position - 1);
                        System.out.println("History Record Deleted Successfully!");
                    }

                    break;
                }

                // UNDO (Stack)
                case 15: {

                    if (undoStack.isEmpty()) {
                        System.out.println("Nothing to Undo!");
                    } else {
                        undo(undoStack.pop(), customers, appointmentQueue);
                    }

                    break;
                }

                // EXIT
                case 16: {

                    System.out.println("Thank you for using Salon Management System!");

                    break;
                }

                default: {

                    System.out.println("Invalid Choice! Try Again.");

                }
            }

        } while (choice != 16);

        input.close();
    }

    // ---------------------------------------------------------------- menu

    static void printMenu() {
        System.out.println("\n===== SALON MANAGEMENT SYSTEM =====");
        System.out.println("1.  Add Customer");
        System.out.println("2.  Search Customer");
        System.out.println("3.  View All Customers");
        System.out.println("4.  Update Customer");
        System.out.println("5.  Delete Customer");
        System.out.println("6.  Add Service");
        System.out.println("7.  View All Services");
        System.out.println("8.  Update Service");
        System.out.println("9.  Delete Service");
        System.out.println("10. Add Appointment");
        System.out.println("11. View Appointments");
        System.out.println("12. Serve Next Customer (Generate Bill)");
        System.out.println("13. View Service History");
        System.out.println("14. Delete Service History Record");
        System.out.println("15. Undo Last Action");
        System.out.println("16. Exit");
    }

    // ---------------------------------------------------------------- undo

    static void undo(UndoAction a, ArrayList<Customer> customers, AppointmentQueue queue) {

        switch (a.type) {

            case ADD_CUSTOMER:
                customers.remove(a.customer);
                System.out.println("Undone: customer " + a.customer.customerName + " was added.");
                break;

            case DELETE_CUSTOMER:
                if (findCustomer(customers, a.customer.customerId) != null) {
                    System.out.println("Cannot restore customer: the ID is already in use.");
                } else {
                    customers.add(Math.min(a.index, customers.size()), a.customer);
                    System.out.println("Undone: customer " + a.customer.customerName + " restored.");
                }
                break;

            case UPDATE_CUSTOMER:
                Customer c = findCustomer(customers, a.customer.customerId);
                if (c != null) {
                    c.customerName = a.customer.customerName;
                    c.phoneNumber = a.customer.phoneNumber;
                }
                System.out.println("Undone: customer update.");
                break;

            case BOOK_APPOINTMENT:
                if (queue.removeAppointment(a.appointment)) {
                    System.out.println("Undone: appointment " + a.appointment.appointmentId + " removed.");
                } else {
                    System.out.println("That appointment was already served.");
                }
                break;
        }
    }

    // ---------------------------------------------------------------- Linear Search

    static Customer findCustomer(ArrayList<Customer> customers, int id) {
        for (Customer c : customers) {
            if (c.customerId == id) return c;
        }
        return null;
    }

    static int indexOfCustomer(ArrayList<Customer> customers, int id) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).customerId == id) return i;
        }
        return -1;
    }

    static ArrayList<Customer> searchByName(ArrayList<Customer> customers, String name) {
        ArrayList<Customer> result = new ArrayList<>();
        String term = name.toLowerCase();
        for (Customer c : customers) {
            if (c.customerName.toLowerCase().contains(term)) result.add(c);
        }
        return result;
    }

    static Service findService(ArrayList<Service> services, int id) {
        for (Service s : services) {
            if (s.serviceId == id) return s;
        }
        return null;
    }

    // ---------------------------------------------------------------- safe input

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    static double readPrice(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(input.nextLine().trim());
                if (value > 0 && !Double.isInfinite(value)) return value;
                System.out.println("Price must be greater than zero!");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid price!");
            }
        }
    }

    static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            if (!text.isEmpty()) return text;
            System.out.println("This field cannot be empty!");
        }
    }

    static String readPhone(String prompt) {
        while (true) {
            System.out.print(prompt);
            String phone = input.nextLine().trim();
            if (phone.matches("[0-9+\\-]{7,15}")) return phone;
            System.out.println("Phone must be 7-15 characters (digits, + or -).");
        }
    }
}