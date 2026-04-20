import java.util.Scanner;
class Subtract{
    int sub(int a , int b){
        return a-b;
    }
    double sub(double a , double b){
        return a - b;
    }
    int sub(int a , int b , int c){
        return ((a-b)-c);
    }
}
public class Driver {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Subtract s = new Subtract();
        int a , b , c ;
        double e , f;
        System.out.println("a : ");
        a = sc.nextInt();
        System.out.println("b : ");
        b = sc.nextInt();
        System.out.println("c : ");
        c = sc.nextInt();
        System.out.println("e : ");
        e = sc.nextDouble();
        System.out.println("f : ");
        f = sc.nextDouble();
        // int result1 = S.sub(a,b);
        int result1 = s.sub(a , b);
        double result2 = s.sub(e , f);
        int result3 = s.sub(a , b , c);
        System.out.println("result1: " +result1);
        System.out.println("result2 : " +result2);
        System.out.println("result3 : " +result3);
        

        
    }
    
}
