import java.awt.*;
import java.awt.event.*;

public class MouseEventExample extends Frame {
    String msg = ""; // message to display

    public MouseEventExample() {
        setSize(400, 300);
        setTitle("Mouse Event Example");
        setVisible(true);

        // Add Mouse Listener and Mouse Motion Listener
        addMouseListener(new MyMouseAdapter(this));
        addMouseMotionListener(new MyMouseAdapter(this));

        // Close window properly
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void paint(Graphics g) {
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString(msg, 120, 150);  // display message in center
    }

    // main method
    public static void main(String[] args) {
        new MouseEventExample();
    }
}

// Adapter class
class MyMouseAdapter extends MouseAdapter implements MouseMotionListener {
    MouseEventExample obj;

    MyMouseAdapter(MouseEventExample obj) {
        this.obj = obj;
    }

    public void mouseClicked(MouseEvent e) {
        obj.msg = "Mouse Clicked";
        obj.repaint();
    }

    public void mousePressed(MouseEvent e) {
        obj.msg = "Mouse Pressed";
        obj.repaint();
    }

    public void mouseReleased(MouseEvent e) {
        obj.msg = "Mouse Released";
        obj.repaint();
    }

    public void mouseEntered(MouseEvent e) {
        obj.msg = "Mouse Entered";
        obj.repaint();
    }

    public void mouseExited(MouseEvent e) {
        obj.msg = "Mouse Exited";
        obj.repaint();
    }

    public void mouseDragged(MouseEvent e) {
        obj.msg = "Mouse Dragged";
        obj.repaint();
    }

    public void mouseMoved(MouseEvent e) {
        obj.msg = "Mouse Moved";
        obj.repaint();
    }
}




Week-12
Write a Java program to list all the files in a directory including the files present in all its sub directories.

import java.io.File;

public class ListFilesRecursive {
    public static void main(String[] args) {
        // Give the path of the directory you want to list
        File folder = new File("E:\\DS programs"); // <-- change path as needed

        listAllFiles(folder);
    }

    // Recursive method to list files
    public static void listAllFiles(File dir) {
        // Get all files and folders inside the directory
        File[] files = dir.listFiles();

        if (files != null) { // check to avoid null pointer exception
            for (File f : files) {
                if (f.isDirectory()) {
                    // If it’s a folder, print its name and call recursively
                    System.out.println("Directory: " + f.getAbsolutePath());
                    listAllFiles(f); // recursive call
                } else {
                    // If it’s a file, print its name
                    System.out.println("File: " + f.getAbsolutePath());
                }
            }
        }
    }
}
