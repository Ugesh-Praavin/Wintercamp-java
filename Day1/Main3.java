import java.util.Scanner;

class Addition {
    int sum;

    // Constructor with arguments
    Addition(int a, int b) {
        sum = a + b;
    }

    void display() {
        System.out.println("Sum = " + sum);
    }
}

public class Main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int x = sc.nextInt();

        System.out.print("Enter second number: ");
        int y = sc.nextInt();

        Addition obj = new Addition(x, y); // constructor called
        obj.display();

        sc.close();
    }
}