import java.util.Random;

class NumberGenerator extends Thread {
    public void run() {
        Random random = new Random();

        while (true) {
            int num = random.nextInt(100); // generate random number 0–99
            System.out.println("\nGenerated Number: " + num);

            if (num % 2 == 0) {
                // even number → create Square thread
                new SquareThread(num).start();
            } else {
                // odd number → create Cube thread
                new CubeThread(num).start();
            }

            try {
                Thread.sleep(1000); // wait 1 second
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted!");
            }
        }
    }
}

// Thread 2: Computes square of even numbers
class SquareThread extends Thread {
    int number;

    SquareThread(int number) {
        this.number = number;
    }

    public void run() {
        int square = number * number;
        System.out.println("Square of " + number + " = " + square);
    }
}

// Thread 3: Computes cube of odd numbers
class CubeThread extends Thread {
    int number;

    CubeThread(int number) {
        this.number = number;
    }

    public void run() {
        int cube = number * number * number;
        System.out.println("Cube of " + number + " = " + cube);
    }
}

// Main class
public class MultiThreadExample {
    public static void main(String[] args) {
        NumberGenerator t1 = new NumberGenerator();
        t1.start(); // start the main generator thread
    }
}
