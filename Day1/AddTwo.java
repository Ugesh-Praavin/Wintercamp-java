import java.util.Scanner;

class Addition {
    int a, b, sum;

    // Constructor used to initialise values
    Addition(int x, int y) {
        a = x;
        b = y;
        sum = a + b;
    }

    void display() {
        System.out.println("First number = " + a);
        System.out.println("Second number = " + b);
        System.out.println("Sum = " + sum);
    }
}

public class AddTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // Values initialised through constructor
        Addition obj = new Addition(num1, num2);
        obj.display();

        sc.close();
    }
}