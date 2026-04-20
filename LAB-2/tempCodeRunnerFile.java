//import java.math.*;
import java.util.Scanner;

public class SumOfDiagonal {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int[][] arr = new int[3][3];
    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 3; j++) {
        arr[i][j] = sc.nextInt();
      }
    }
    int sum = 0;
    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 3; j++) {
        if (i == j) {
          sum += arr[i][j];
        }
      }
    }
    System.out.println("Left:- " + sum);
    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 3; j++) {
        if (i+j == 2) {
          sum += arr[i][j];
        }
      }
    }
    System.out.println("Right:- " + sum);
  }
}

