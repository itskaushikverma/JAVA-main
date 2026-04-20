public class Objects {
    static int count = 0;
    public Objects(){
         count = count +1;
    }
    public static void main(String args[]){
        Objects Obj1 = new Objects();
        Objects Obj2 = new Objects();
        Objects Obj3 = new Objects();
        Objects Obj4 = new Objects();
        Objects Obj5 = new Objects();
        System.out.println(Objects.count);
        
    }

}
