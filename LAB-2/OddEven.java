import java.util.Scanner;
public class OddEven {
    public static void main(String args[]){
        int n;
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[10];
        System.out.println("Enter the no. you want to input : ");
        for(int i =0 ; i<10 ; i++){
            arr[i] =sc.nextInt(); 
        }
        System.out.println("Even no. are : ");
        for(int i =0 ; i<10 ; i++){
            if(arr[i] % 2 == 0){
                System.out.println(arr[i]);
            }
        }
        System.out.println("Odd no. are : ");
        for(int i =0 ; i<10 ; i++){
            if(arr[i] % 2 != 0){
                System.out.println(arr[i]);
            }
        }
        
        }
    }

