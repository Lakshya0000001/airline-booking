import java.util.Scanner;

class Circle {
    double radius;
    Scanner sc = new Scanner(System.in);

    void getRadius() {
        System.out.print("Enter the radius of the sphere: ");
        radius = sc.nextDouble();
    }
}

class Area extends Circle {
    double area;

    void calculate() {
        area = Math.PI * radius * radius;
    }

    void displayArea() {
        System.out.println("Area of Circle: " + area);
    }
}

class Volume extends Area {
    double volume;

    void calculateVolume() {
        volume = (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }

    void displayVolume() {
        System.out.println("Volume of Sphere: " + volume);
    }
}

public class Expt8 {
    public static void main(String[] args) {
        Volume v = new Volume();
        v.getRadius();
        v.calculate();
        v.displayArea();
        v.calculateVolume();
        v.displayVolume();
    }
}