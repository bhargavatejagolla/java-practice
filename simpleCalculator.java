import java.util.Scanner;

class Calculator{
    int add(int a ,int b){
        return a+b;
    }
    int subtract(int a ,int b)
    {
        return a-b;
    }
    int multiply(int a ,int b){
        return a*b;
    }
    double divide(int a,int b){
        if(b==0){
            System.out.println("Error:Division by zero");
        }
        return a/b;
    }
}
public class simpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator cal = new Calculator();
        System.out.println("Enter first number:");
        int num1 = sc.nextInt();
        System.out.println("Enter second number:");
        int num2 = sc.nextInt();
        System.out.println("Choose the operations:+ - % /");
        char op  = sc.next().charAt(0);
        double result = 0;
        switch (op) {
            case '+':
                result= cal.add(num1, num2);
                break;
            case '*':
                result= cal.multiply(num1, num2);
                break;
            case '-':
                result = cal.subtract(num1, num2);
                break;  
            case '/':
                result  = cal.divide(num1, num2);
                break;

            default:
            System.out.println("Invalid operator");
                break;
        }
        System.out.println("result:"+result);
    }
}