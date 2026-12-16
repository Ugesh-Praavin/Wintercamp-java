import java.util.Scanner;

class Addition {
    // Method with return type and with arguments
    int add(int a, int b) {
        return a + b;
    }
}

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int x = sc.nextInt();

        System.out.print("Enter second number: ");
        int y = sc.nextInt();

        Addition obj = new Addition(); // object created
        int sum = obj.add(x, y); // arguments passed, value returned

        System.out.println("Sum = " + sum);
        sc.close();
    }
}