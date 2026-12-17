import java.util.Scanner;

class Addition {
    private int a;
    private int b;
    private int sum;

    // Constructor - ONLY initialisation using this
    Addition(int a, int b) {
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

    public int getSum() {
        return this.sum;
    }

    // Separate method - ONLY operation
    void calculate() {
        this.sum = this.a + this.b;
    }

    void display() {
        System.out.println("First number = " + getA());
        System.out.println("Second number = " + getB());
        System.out.println("Sum = " + getSum());
    }
}

public class Encap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        Addition obj = new Addition(num1, num2);
        obj.calculate();
        obj.display();

        sc.close();
    }
}