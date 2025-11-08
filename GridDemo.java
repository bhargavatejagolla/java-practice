import java.awt.*;

public class GridDemo extends Frame {
    public GridDemo() {
        setLayout(new GridLayout(2, 3)); // 2 rows, 3 columns

        // Add 6 buttons
        for (int i = 1; i <= 6; i++) {
            add(new Button("Button " + i));
        }

        setTitle("GridLayout Demo");
        setSize(300, 200);
        setVisible(true);
    }

    public static void main(String[] args) {
        new GridDemo();
    }
}
