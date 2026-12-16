import java.util.Scanner;

class Addition {
    int a, b, sum;

    // Default Constructor - no arguments
    Addition() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        a = sc.nextInt();
        System.out.print("Enter second number: ");
        b = sc.nextInt();
        sum = a + b;
        sc.close();
    }

    void display() {
        System.out.println("Sum = " + sum);
    }
}

public class DefaultConstructor {
    public static void main(String[] args) {
        Addition obj = new Addition(); // default constructor called
        obj.display();
    }
}