class Apple {
    void show() {
        System.out.println("This is the show method of Apple");
    }
}

class Banana extends Apple {
    void show() {
        System.out.println("This is the show method of Banana");
    }
}

class Cherry extends Apple {
    void show() {
        System.out.println("This is the show method of Cherry");
    }
}

public class q3 {
    public static void main(String[] args) {
        Apple fruit1 = new Banana();
        Apple fruit2 = new Cherry();
        
        fruit1.show(); // Dynamic method dispatch - calls show() of Banana
        fruit2.show(); // Dynamic method dispatch - calls show() of Cherry
    }
}