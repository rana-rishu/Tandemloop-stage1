import java.util.Scanner;

class Calculator {
    double a, b;
    String operator;

    Calculator(double a, double b, String operator) {
        this.a = a;
        this.b = b;
        this.operator = operator.toLowerCase();

    }

    double calculate() {
        switch (operator) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                return b != 0 ? a / b : 0;
            default:
                return Double.NaN;
        }
    }

}

public class Program1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number a and b: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        System.out.print("Enter the operator( + , - , * , /): ");
        String operator = sc.next();
        sc.close();
        Calculator calculator = new Calculator(a, b, operator);
        double result = calculator.calculate();
        if (Double.isNaN(result)) {
            System.out.println("Invalid operator");
        } else if (operator.equals("/") && b == 0) {
            System.out.print("Division by zero is not allowed ");
        } else {
            System.out.print("The result is: " + result);
        }
    }
}