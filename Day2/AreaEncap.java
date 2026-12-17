import java.util.Scanner;

class Area {
    private int a;
    private int b;
    private int area;

    // Constructor - ONLY initialisation using this
    Area(int a, int b) {
        this.a = a;
        this.b = b;
    }

    // Setters
    public void setA(int a) {
        this.a = a;
    }

    public void setB(int b) {
        this.b = b;
    }

    // Getters
    public int getA() {
        return this.a;
    }

    public int getB() {
        return this.b;
    }

    public int getArea() {
        return this.area;
    }

    // Separate method - ONLY operation
    void calculate() {
        this.area = this.a * this.b;
    }

    void display() {
        System.out.println("Length = " + getA());
        System.out.println("Width = " + getB());
        System.out.println("Area = " + getArea());
    }
}

public class AreaEncap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        int num1 = sc.nextInt();

        System.out.print("Enter width: ");
        int num2 = sc.nextInt();

        Area obj = new Area(num1, num2);
        obj.calculate();
        obj.display();

        sc.close();
    }
}