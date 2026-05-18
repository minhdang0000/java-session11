package Kha1;

public abstract class Shape {
    private String name;
    public abstract double getArea();
    public abstract double getPerimeter();
    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void displayInfo() {
        System.out.println("Tên hình: " +name);
    }
}
