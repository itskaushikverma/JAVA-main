import java.util.Scanner;

class TwoDimensions {

  double length;
  double width;
  double cost = 40;

  TwoDimensions(double length, double width) {
    this.length = length;
    this.width = width;
  }

  double totalCost() {
    return this.length * this.width * cost;
  }
}

class ThreeDimensions extends TwoDimensions{

  double height;
  double cost = 60;

  ThreeDimensions(double length, double width, double height) {
    super(length, width); // calling the constructor of parent class
    this.height = height;
  }

  double totalCost() {
    return this.length * this.width * cost;
  }
}

public class q1 {

  public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    TwoDimensions sheet1 = new TwoDimensions(20, 20);
    ThreeDimensions sheet2 = new ThreeDimensions(20, 20, 20);
    System.out.println("Cost for a two dimensional paper : " + sheet1.totalCost());
    System.out.println("Cost for a three dimensional paper : " + sheet2.totalCost());
  }
}
// import java.util.Scanner; //import scanner

// class TwoDimension {

//   double length;
//   double width;
//   double cost = 40;

//   //!Constructor
//   TwoDimension(double length, double width) {
//     this.length = length;
//     this.width = width;
//   }

//   double totalCost() {
//     return this.length * this.width * this.cost;
//   }
// }

// class ThreeDimension extends TwoDimension {

//   double height;
//   double cost = 60;

//   ThreeDimension(double lenght, double width, double height) {
//     super(lenght, width);
//     this.height = height;
//   }

//   double totalCost() {
//     return this.length * this.width * this.cost * this.height;
//   }
// }

// public class q1 {

//   public static void main(String[] args) {
//     // Scanner sc = new Scanner(System.in);
//     TwoDimension sheet = new TwoDimension(4.5, 6.3);
//     System.out.println("Cost of sheet = " + sheet.totalCost());

//     ThreeDimension sheet = new ThreeDimension(4.5, 6.3, 7.5);
//     System.out.println("Cost of sheet = " + sheet.totalCost());
//   }
// }