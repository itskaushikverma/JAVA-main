import java.math.*;
import java.util.Scanner;

class rough {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int k, count = 0;
    System.out.println("Enter the limit of the array");
    k = sc.nextInt();
    int[] num = new int[k];
    System.out.println("Enter the number");
    for (int i = 0; i < k; i++) {
      num[i] = sc.nextInt();
    }
    int search_num;
    for (int i = 0; i < k; i++) {
      count = 0;
      search_num = num[i];
      for (int j = 0; j < k; j++) {
        if (num[j] == search_num) {
          count++;
        }
      }
      System.out.println("The occurrence of " + num[i] + " is : " + count);
    }
  }
}
