import java.util.Scanner;

// Parent class
class A {
    int a, b;
}

// Child of A - Hierarchical branch 1
class B extends A {
    int area;
}

// Child of A - Hierarchical branch 2
class C extends A {
    void show() {
        System.out.println("a = " + a + ", b = " + b);
    }
}

// Child of B - Multilevel branch
class D extends B {
    void area() {
        area = a * b;
        System.out.println("Area = " + area);
    }
}

public class AreaHierarchical {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        D obj = new D();

        System.out.print("Enter length: ");
        obj.a = sc.nextInt();

        System.out.print("Enter width: ");
        obj.b = sc.nextInt();

        obj.area();
        sc.close();
    }
}