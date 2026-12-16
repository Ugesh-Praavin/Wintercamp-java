import java.util.Scanner;

class Addition {
    int a, b, sum;

    // Constructor - ONLY initialisation
    Addition(int x, int y) {
        a = x;
        b = y;
    }

    // Separate method - ONLY operation
    void calculate() {
        sum = a + b;
    }

    void display() {
        System.out.println("Sum = " + sum);
    }
}

public class UseConstructor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        Addition obj = new Addition(num1, num2); // only initialisation
        obj.calculate(); // operation in separate method
        obj.display();

        sc.close();
    }
}