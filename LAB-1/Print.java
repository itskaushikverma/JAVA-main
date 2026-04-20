import java.util.Scanner;

class Print {

  public static void main(String[] args) {
    String name;
    int rollno;
    char section;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your name :");
    name = sc.next();
    System.out.println("Enter your roll no. :");
    rollno = sc.nextInt();
    System.out.println("Enter your section :");
    section = sc.next().charAt(0);
    System.out.println("Roll " + rollno);
    System.out.println("Name " + name);
    System.out.println("Section " + section);
  }
}
