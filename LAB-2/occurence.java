import java.util.Scanner;
public class occurence {
    public static void main(String args[]){
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the no. of elements : ");
        n = sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the elements :");
        for(int i =0 ; i<n ; i++){
            arr[i] = sc.nextInt();
        }
        for(int i =0 ; i<n ; i++){
            int count = 1;
           for(int j =i+1 ;j<n ; j++){
            if(arr[j]==arr[i]){
                count++;
            }
           }
           System.out.println("no. of occurence of" +arr[i]+" is" +count);
        }
       
    }
}
