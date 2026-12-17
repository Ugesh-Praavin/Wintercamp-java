import java.util.Scanner;

class Addition {
    private int a;
    private int b;
    private int sum;

    // Constructor - ONLY initialisation using this
    Addition(int a, int b) {
        this.a = a;
        this.b = b;
    }

    // Separate method - ONLY operation
    void calculate() {
        this.sum = this.a + this.b;
    }

    void display() {
        System.out.println("Sum = " + this.sum);
    }
}

public class Access {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        Addition obj = new Addition(num1, num2);
        obj.calculate();
        obj.display();

        sc.close();
    }
}