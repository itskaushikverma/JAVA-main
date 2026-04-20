import java.util.Scanner;

class Palindrome {

  public static void main(String[] args) {
    int n, rev, r;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter no.");
    n = sc.nextInt();
    int original;
    original = n;
    while (n > 0) {
      rev = n % 10;
      r = rev * 10 + n;
      n = n / 10;
    }
    if (original == r) {
      System.out.println("palindrome");
    } else {
      System.out.println("not a palindrome");
    }
  }
}
