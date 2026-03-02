import java.util.Scanner;
public class DoubleOpt {
    public static void main(String[] args){
        double a, b, c;
        Scanner sc=new Scanner(System.in);

        System.out.print("enter the values of a, b, c: ");
        a=sc.nextDouble();
        b=sc.nextDouble();
        c=sc.nextDouble();

        System.out.println((a + b * c)+" "+(a * b + c)+" "+(c + a / b)+" "+(a % b + c));
    }
}
