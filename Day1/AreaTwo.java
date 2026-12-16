import java.util.Scanner;

class Area {
    int a, b, sum;

    // Constructor used to initialise values
    Area(int x, int y) {
        a = x;
        b = y;
        area = a * b;
    }

    void display() {
        System.out.println("Length = " + a);
        System.out.println("Width = " + b);
        System.out.println("Area = " + area);
    }
}

public class AreaTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        int num1 = sc.nextInt();

        System.out.print("Enter width: ");
        int num2 = sc.nextInt();

        // Values initialised through constructor
        Area obj = new Area(num1, num2);
        obj.display();

        sc.close();
    }
}