import java.util.Scanner;
public class FirstName {
    public static void main(String args[]){
    String Fn;
    String ln;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter name : ");
    Fn = sc.nextLine();
    ln = sc.nextLine();
    System.out.println(Fn+" "+ln);
    }
}
