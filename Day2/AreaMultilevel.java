import java.util.Scanner;

// Parent class
class A {
    int a, b;
}

// Intermediate class
class B extends A {
    int area;
}

// Child class
class C extends B {
    void area() {
        area = a * b;
        System.out.println("Area = " + area);
    }
}

public class AreaMultilevel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        C obj = new C();

        System.out.print("Enter length: ");
        obj.a = sc.nextInt();

        System.out.print("Enter width: ");
        obj.b = sc.nextInt();

        obj.area();
        sc.close();
    }
}