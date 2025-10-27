import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many odd numbers you want to print:");
        int a = sc.nextInt();
        sc.close();
        System.out.println("odd number are:");
        for (int i = 1; i <= a; i++) {
            System.out.print((2 * i - 1) + " ");
        }
    }
}
