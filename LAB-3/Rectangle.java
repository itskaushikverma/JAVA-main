import java.util.Scanner;
public class Rectangle {
    double length;
    double breadth , area , perimeter;
    void read(double length , double breadth){
        this.length = length;
        this.breadth = breadth;
    }
    void calculate(){
         area = length * breadth;
         perimeter = 2*(length + breadth);
    }
    public void display(){
        System.out.println("area : "+area);
        System.out.println("perimeter : "+perimeter);
       
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Rectangle R = new Rectangle();
        double length, breadth;
        System.out.println("Enter length : ");
        length = sc.nextDouble();
        System.out.println("Enter Breadth : ");
        breadth = sc.nextDouble();
        R.read(length, breadth);
        R.calculate();
        R.display();
    }
}
