import java.util.Scanner;

// Parent class
class A {
    int a, b;
}

// Intermediate class
class B extends A {
    int sum;
}

// Child class
class C extends B {
    void add() {
        sum = a + b;
        System.out.println("Sum = " + sum);
    }
}

public class Multilevel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        C obj = new C();

        System.out.print("Enter first number: ");
        obj.a = sc.nextInt();

        System.out.print("Enter second number: ");
        obj.b = sc.nextInt();

        obj.add();
        sc.close();
    }
}