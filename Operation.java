import java.util.Scanner;
public class Operation {
    public static void main(String[] args){
        double num1, num2, quo, rem;

        Scanner sc = new Scanner(System.in);
        System.out.print("enter the first number: ");
        num1=sc.nextDouble();
        System.out.print("enter the second number: ");
        num2=sc.nextDouble();

        quo=num1/num2;
        rem=num1%num2;

        System.out.println("The Quotient is "+quo+" and Reminder is "+rem+" of two number "+num1+" and "+num2);
    }
}
