import java.util.Scanner;

class Area1 {
   
    int areaSquare(int a, int b) {
        return a * b;
    }
}

public class Area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        int x = sc.nextInt();

        System.out.print("Enter width: ");
        int y = sc.nextInt();

        Area1 obj = new Area1(); 
        int sum = obj.areaSquare(x, y); 

        System.out.println("Area of Square = " + sum);
        sc.close();
    }
}