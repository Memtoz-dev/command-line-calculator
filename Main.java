import java.util.Scanner;
public class Main {
    public static void main(String[]args){

        Scanner input1 = new Scanner(System.in);
        System.out.println("Type your first number:");

        int num1 = input1.nextInt();

        Scanner input2 = new Scanner(System.in);
        System.out.println("Type your second number:");

        int num2 = input2.nextInt();

        Scanner operatorInput = new Scanner(System.in);
        System.out.println("Choose your operator:");
        System.out.println("+, -, /, *");

        char operator = operatorInput.next().charAt(0);

        switch(operator){

            case '+':
            System.out.println(num1 + num2);
            break;

            case '-':
            System.out.println(num1 - num2);
            break;

            case '/':
            System.out.println(num1 / num2);
            break;

            case '*':
            System.out.println(num1 * num2);
            break;

            default:
            System.out.println("Not a valid operation.");

        }
    }
}