import java.util.Scanner;
public class Calculator{
    public static void main(String[] args){
        //String operator;
        double num1, num2, add, sub, mult, div;

        Scanner input = new Scanner(System.in);

        //System.out.println("write add/sub/mult/div to use the operators: ");
        //operator = input.nextLine();

        System.out.println("enter first number: ");
        num1 = input.nextDouble();

        System.out.println("enter second number: ");
        num2 = input.nextDouble();

        add=num1+num2;
        sub=num1-num2;
        mult=num1*num2;
        div=num1/num2;
        System.out.println("the addition, subtraction, multiplication and division value of two numbers are: "+add+" ,"+sub+" ,"+mult+" and"+div);
/*
        if(operator.equals("add")){
            add=num1+num2;
            System.out.println("addition: "+add);
        }
        else if(operator.equals("sub")){
            if(num1>num2){
                sub=num1-num2;
                System.out.println("subtraction: "+sub);
            }
            else{
                sub=num2-num1;
                System.out.println("subtraction: "+sub);
            }
        }
        else if(operator.equals("mult")){
            mult=num1*num2;
            System.out.println("Multiplication: "+mult);
        }
        else if(operator.equals("div")){
            div=num1/num2;
            System.out.println("division: "+div);
        }
        else{
            System.out.println("invalid");
        }
            */
    }
}