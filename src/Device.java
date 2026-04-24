public class Device {
    private String type;
    private double price;
    private String owner;
    private static int devicecount = 0;
    public Device(String type, double price, String owner) {
        this.type = type;
        this.price = price;
        this.owner = owner;
        devicecount++; 
    }
    public void displayinf() {
        System.out.println("Device: " + type + ", Owner: " + owner + ", Price: " + price);
    }
    public void updateprice(double newprice) {
        this.price = newprice;
    }
    public static int getdevicecount() {
        return devicecount;
    }
    public static void main(String[] args) {
        Device device1 = new Device("phone", 1500, "sara");
        Device device2 = new Device("laptop", 3000, "ali");

        device1.displayinf();
        device2.displayinf();

        System.out.println("After update:");
        device1.updateprice(17000);
        device1.displayinf(); 
        System.out.println("Total devices created: " + Device.getdevicecount());
    }
} 