package Gioi2;

public class Main {
    public static void main(String[] args) {
        Device[] devices = new Device[3];
        devices[0] = new SmartPhone(1, "iPhone 15 Pro");
        devices[1] = new Laptop(2, "MacBook Pro M3");
        devices[2] = new Television(3, "Sony Bravia 4K");
        for (Device device : devices) {
            System.out.println("Đang xử lý thiết bị: [ID: " + device.getId() + "] " + device.getName());
            device.turnOn();
            device.turnOff();
            if(device instanceof Connectable) {
                ((Connectable) device).connectWifi();
            }
            if(device instanceof Chargeable){
                ((Chargeable) device).charge();
            }
        }
    }
}
