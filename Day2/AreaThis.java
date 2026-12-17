import java.util.Scanner;

class Area {
    int a, b, area;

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

public class AreaThis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Length: ");
        int num1 = sc.nextInt();

        System.out.print("Enter Width: ");
        int num2 = sc.nextInt();

        Area obj = new Area(num1, num2);
        obj.calculate();
        obj.display();

        sc.close();
    }
}