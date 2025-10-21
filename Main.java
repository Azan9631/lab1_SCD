package simpleCalculator;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Pehla number daalo:");
        double num1 = sc.nextDouble();

        System.out.println("Doosra number daalo:");
        double num2 = sc.nextDouble();

        System.out.println("Operation choose karo: +, -, *, /");
        char op = sc.next().charAt(0);

        double result;

        switch(op) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if(num2 != 0)
                    result = num1 / num2;
                else {
                    System.out.println("Error: Zero se divide nahi kar sakte");
                    return;
                }
                break;

            default:
                System.out.println("Invalid operation");
                return;
        }

        System.out.println("Result: " + result);
        sc.close();
    }
}
