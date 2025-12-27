
import java.util.Scanner;

class Calculator {

    double a, b;
    String operation;

    void input() {
        Scanner sc = new Scanner(System.in);
        a = sc.nextDouble();
        b = sc.nextDouble();
        operation = sc.next();
    }

    void calculate() {
        switch (operation) {
            case "add":
                System.out.println(a + b);
                break;

            case "subtract":
                System.out.println(a - b);
                break;

            case "multiply":
                System.out.println(a * b);
                break;

            case "divide":
                if (b != 0) {
                    System.out.println(a / b);
                } else {
                    System.out.println("Enter a valid input");
                }
                break;

            default:
                System.out.println("Operation not found!");
        }
    }
}

public class Problem1 {

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        calc.input();
        calc.calculate();
    }
}
