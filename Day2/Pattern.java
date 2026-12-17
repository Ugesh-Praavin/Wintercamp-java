import java.util.Scanner;

public class Pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many rows: ");
        int n = sc.nextInt();
        char space=' ';
        System.out.println("Pattern:");
        for(int i=0;i<n;i++){
            System.out.print(" ".repeat(n-i-1));
            for(int j=0;j<=i;j++){
                System.out.print(j+1);
            }
            System.out.println();
        }

      
        sc.close();
    }
}