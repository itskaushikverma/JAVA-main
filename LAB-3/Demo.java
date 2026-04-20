 class Box {
    double length;
    double width;
    double height;
    double volume( double length , double width ,double height){
    this.length = length;
    this.width = width;
    this.height = height;
    System.out.println("Volume :");
    double v = (this.length*this.width*this.height);
    return v;

    }
}

public class Demo{
    public static void main(String args[]){
        Box b = new Box();
       double vol = b.volume(5, 6, 3);
        System.out.println("volume : "+vol);
    }
}