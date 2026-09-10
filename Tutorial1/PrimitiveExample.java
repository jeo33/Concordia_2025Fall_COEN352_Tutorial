import javax.swing.*;

public class PrimitiveExample {
    public static void main(String[] args) {
        int number = 10;
        incrementPrimitiveInt(number);
        System.out.println("Out function: " + number);
    }

    private static void incrementPrimitiveInt(int n) {
        ++n;
        System.out.println("In function: " + n);
    }
}