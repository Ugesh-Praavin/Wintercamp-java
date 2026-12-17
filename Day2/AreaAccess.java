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

    // Separate method - ONLY operation
    void calculate() {
        this.area = this.a * this.b;
    }
    

    void display() {
        System.out.println("Area = " + this.area);
    }
}

public class AreaAccess {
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