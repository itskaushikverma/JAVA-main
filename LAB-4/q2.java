import java.util.Scanner;
class plate
{
    double length,width;
    plate(double length,double width)
    {
        this.length=length;
        this.width=width;
    }
    void dplate()
    {
        System.out.println("The dimension of the plate");
        System.out.println("Length :"+this.length);
        System.out.println("Width :"+this.width);
    }

}
class box extends plate
{
    double height;
    box(double length,double width,double height)
    {
        super(length,width);
        this.height=height;
    }
    void dbox()
    {
        System.out.println("The dimension of the box");
        System.out.println("Length :"+this.length);
        System.out.println("Width :"+this.width);
        System.out.println("Height :"+this.height);
    }

}
class wood_box extends box
{
    double thick;
    wood_box(double length,double width,double height,double thick)
    {
        super(length,width,height);
        this.thick=thick;
    }
    void dwood_box()
    {
        System.out.println("The dimension of the wood box");
        System.out.println("Length :"+this.length);
        System.out.println("Width :"+this.width);
        System.out.println("Height :"+this.height);
        System.out.println("Thickness :"+this.thick);
    }

}
class q2
{
    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        double l1,b1,h1,t1;
        System.out.println("Enter the length");
        l1=sc.nextDouble();
        System.out.println("Enter the width");
        b1=sc.nextDouble();
        System.out.println("Enter the height");
        h1=sc.nextDouble();
        System.out.println("Enter the thickness");
        t1=sc.nextDouble();
        plate p1=new plate(l1,b1);
        box x1=new box(l1,b1,h1);
        wood_box wb1=new wood_box(l1,b1,h1,t1);
        p1.dplate();
        x1.dbox();
        wb1.dwood_box(); 
    }
}