import java.util.Scanner;

class Addition {
    int a, b;

    void getNumbers() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        a = sc.nextInt();
        System.out.print("Enter second number: ");
        b = sc.nextInt();
        sc.close();
    }

    int add() {
        return a + b;
    }
}

public class Main {
    public static void main(String[] args) {
        Addition obj = new Addition(); // object created
        obj.getNumbers();
        int sum = obj.add();
        System.out.println("Sum = " + sum);
    }
}