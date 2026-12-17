import java.util.Scanner;

// Parent class
class A {
    int a, b;
}

// Child of A - Hierarchical branch 1
class B extends A {
    int sum;
}

// Child of A - Hierarchical branch 2
class C extends A {
    void show() {
        System.out.println("a = " + a + ", b = " + b);
    }
}

// Child of B - Multilevel branch
class D extends B {
    void add() {
        sum = a + b;
        System.out.println("Sum = " + sum);
    }
}

public class Hierarchical {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        D obj = new D();

        System.out.print("Enter first number: ");
        obj.a = sc.nextInt();

        System.out.print("Enter second number: ");
        obj.b = sc.nextInt();

        obj.add();
        sc.close();
    }
}