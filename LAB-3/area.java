import java.util.Scanner;

class AreaCalculator{
    double area(double radius) {
        return 3.14 * radius * radius;
    }

    double area(double base, double height) {
        return 0.5 * base * height;
    }

    double area(double sideLength,int n) {
        return sideLength * sideLength;
    }
}

 class area {
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);
        AreaCalculator calculator = new AreaCalculator();

        System.out.println("Choose a shape to calculate area:");
        System.out.println("1. Circle");
        System.out.println("2. Triangle");
        System.out.println("3. Square");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter the radius of the circle: ");
                double radius = scanner.nextDouble();
                double circleArea = calculator.area(radius);
                System.out.println("Area of the circle: " + circleArea);
                break;

            case 2:
                System.out.print("Enter the base of the triangle: ");
                double base = scanner.nextDouble();
                System.out.print("Enter the height of the triangle: ");
                double height = scanner.nextDouble();
                double triangleArea = calculator.area(base, height);
                System.out.println("Area of the triangle: " + triangleArea);
                break;

            case 3:
                System.out.print("Enter the side length of the square: ");
                double sideLength = scanner.nextDouble();
                double squareArea = calculator.area(sideLength,0);
                System.out.println("Area of the square: " + squareArea);
                break;

            default:
                System.out.println("Invalid choice. Please choose 1, 2, or 3.");
        }

        // scanner.close();
    }
}