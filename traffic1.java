import java.awt.event.*;
import java.awt.*;
import javax.swing.*;

class A1 extends JFrame implements ItemListener {
    public JLabel l1, l2;
    public JRadioButton r1, r2, r3;
    public JPanel p, p1;
    CheckboxGroup lngGrp;

    public A1() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(2, 1));
        setSize(800, 400);
        p = new JPanel(new FlowLayout());
        p1 = new JPanel(new FlowLayout());
        l1 = new JLabel();
        Font f = new Font("Verdana", Font.BOLD, 60);
        l1.setFont(f);
        p.add(l1);
        add(p);
        l2 = new JLabel("Select Lights");
        p1.add(l2);
        lngGrp = new CheckboxGroup();
        Checkbox r1 = new Checkbox("Red Light", lngGrp, true);
        r1.setBackground(Color.RED);
        r1.addItemListener(this);
        p1.add(r1);

        Checkbox r2 = new Checkbox("Yellow Light", lngGrp, true);
        r2.setBackground(Color.YELLOW);
        r2.addItemListener(this);
        p1.add(r2);

        Checkbox r3 = new Checkbox("Green Light", lngGrp, true);
        r3.setBackground(Color.GREEN);
        r3.addItemListener(this);
        p1.add(r3);

        add(p1);
        setVisible(true);

    }

    public void itemStateChanged(ItemEvent e) {
        Checkbox chk = lngGrp.getSelectedCheckbox();
        switch (chk.getLabel()) {
            case "Red Light":
                l1.setText("STOP");
                l1.setForeground(Color.red);
                break;
            case "Yellow Light":
                l1.setText("Ready");
                l1.setForeground(Color.YELLOW);
                break;
            case "Green Light":
                l1.setText("Go");
                l1.setForeground(Color.GREEN);
                break;
        }
    }
}

public class traffic1 {
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        A1 a = new A1();
    }
}
