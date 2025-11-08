import java.util.ArrayList;

class Box<T> {
    T item;

    Box(T item) {
        this.item = item;
    }

    void showType() {
        System.out.println("Type: " + item.getClass().getName());
    }
}

public class GenericExample {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>(123);
        Box<String> strBox = new Box<>("Hello");

        intBox.showType();
        strBox.showType();
        
    }
}
