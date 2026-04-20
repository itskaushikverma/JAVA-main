import java.util.Scanner;

class Rectangle {
    private double length;
    private double breadth;

    // Default constructor
    public Rectangle() {
        this.length = 0;
        this.breadth = 0;
    }

    // Parameterized constructor
    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public double calculateArea() {
        return length * breadth;
    }
}

public class construct{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Using default constructor
        Rectangle defaultRectangle = new Rectangle();
        System.out.println("Area of rectangle with default values: " + defaultRectangle.calculateArea());

        // Using parameterized constructor
        System.out.println("Enter length of the rectangle:");
        double length = scanner.nextDouble();
        System.out.println("Enter breadth of the rectangle:");
        double breadth = scanner.nextDouble();

        Rectangle userRectangle = new Rectangle(length, breadth);
        System.out.println("Area of rectangle with user input values: " + userRectangle.calculateArea());

        scanner.close(); // Close scanner
    }
}