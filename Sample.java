import java.util.*;

abstract class shape{
    int x = 3,y =5;
    abstract void printArea();
}

class rectangle extends shape{
    void printArea(){
        System.out.println("Rectangle area:"+(x*y));
    }
}
class circle extends shape{
    void printArea(){
        System.out.println("Circle area "+(0.5*x*y));
    }
}

public class Sample{
    public static void main(String[] args) {
        rectangle r = new rectangle();
        circle c = new circle();
        c.printArea();
    }
}