import java.util.Scanner;

// Parent class
class A {
    int a, b;
}

// Child class
class B extends A {
    int sum;

    void add() {
        sum = a + b;
        System.out.println("Sum = " + sum);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        B obj = new B();

        System.out.print("Enter first number: ");
        obj.a = sc.nextInt();

        System.out.print("Enter second number: ");
        obj.b = sc.nextInt();

        obj.add();
        sc.close();
    }
}