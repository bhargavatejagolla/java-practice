import java.awt.*;
import java.awt.event.*;

public class CardDemo extends Frame implements ActionListener {
    CardLayout card;
    Panel p;

    public CardDemo() {
        card = new CardLayout();
        p = new Panel(card);

        // Create 2 cards
        p.add("1", new Button("This is Card 1"));
        p.add("2", new Button("This is Card 2"));

        // Buttons to switch cards
        Button b1 = new Button("Next");
        b1.addActionListener(this);

        add(p);
        add(b1, BorderLayout.SOUTH);

        setTitle("CardLayout Demo");
        setSize(300, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        card.next(p); // Switch to next card
    }

    public static void main(String[] args) {
        new CardDemo();
    }
}
