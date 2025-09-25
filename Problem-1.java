import java.util.*;
class Problem1{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        System.out.println("Enter first number : ");
        double a = in.nextDouble();

        System.out.println("Enter second number : ");
        double b = in.nextDouble();

        System.out.println("Enter operation (add, subtract, multiply, divide)");
        String operation = in.next();

        System.out.println("Your result is : "+ calculator(a, b, operation));

        in.close();
    }

    public static double calculator(double a, double b, String operation){
        double result = 0;
        switch (operation.toLowerCase()) {
            case "add":
                return a + b;
            case "subtract":
                return a - b;
            case "multiply":
                return a * b;
            case "divide":
                if(b==0){
                    System.out.println("cannot divide by zero..!");
                    return Double.NaN;
                }
                return a / b;
            default:
                System.out.println("Invalid Operation");
                return Double.NaN;
        }
    }
}