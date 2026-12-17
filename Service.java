public class Service {

    int serviceId;
    String serviceName;
    double price;

    public Service(int id, String name, double servicePrice) {
        serviceId = id;
        serviceName = name;
        price = servicePrice;
    }

    public void displayService() {
        System.out.println("Service ID: " + serviceId);
        System.out.println("Service Name: " + serviceName);
        System.out.println("Price: Rs. " + price);
        System.out.println("----------------------");
    }
}
