import java.util.Scanner;

class Area2 {
    int area;

    // Constructor with arguments
    Area2(int a, int b) {
        area = a * b;
    }

    void display() {
        System.out.println("Area = " + area);
    }
}

public class Area2Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        int x = sc.nextInt();

        System.out.print("Enter width: ");
        int y = sc.nextInt();

        Area2 obj = new Area2(x, y); // constructor called
        obj.display();

        sc.close();
    }
}