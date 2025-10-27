import java.util.Scanner;

public class Program3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int a = sc.nextInt();
        sc.close();
        int limit = (a % 2 == 0) ? a - 1 : a;
        System.out.println(" odd number are:");
        for (int i = 1; i <= limit; i++) {
            System.out.print((2 * i - 1) + " ");
        }
    }

}
