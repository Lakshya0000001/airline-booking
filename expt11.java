class PrintNumbers implements Runnable {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Number: " + i);
        }
    }
}
class PrintSquares implements Runnable {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Square: " + (i * i));
        }
    }
}
public class expt11 {
    public static void main(String[] args) {
        Thread t1 = new Thread(new PrintNumbers());
        Thread t2 = new Thread(new PrintSquares());

        t1.start();
        t2.start();
    }
}
