import java.util.Scanner;

// Parent class
class A {
    int a, b;
}

// Child class
class B extends A {
    int sum;
    int area;

    void area() {
        area = a * b;
        System.out.println("Area = " + area);
    }
}

public class AreaInheritance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        B obj = new B();

        System.out.print("Enter length: ");
        obj.a = sc.nextInt();

        System.out.print("Enter width: ");
        obj.b = sc.nextInt();

        obj.area();
        sc.close();
    }
}