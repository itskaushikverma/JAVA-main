
import java.util.Scanner;
public class SortNumberList {
    public static void main(String args[]){
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. of elements you want to sort");
        n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Elements are : ");
        for(int i =0 ; i<n ; i++){
           arr[i]=sc.nextInt();
        }
        
        for(int i =0 ; i<n ; i++){
            for(int j = i+1 ; j<n ; j++){
                if(arr[j]<arr[i]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("Sorted elements are : ");
        for(int i =0 ; i<n ; i++){
            System.out.println(arr[i]) ;
         }
        
    }
    
}
