import java.util.Scanner;
public class IntOperation {
    public static void main(String[] args){
        int a, b, c;
        Scanner sc=new Scanner(System.in);

        System.out.print("enter the values of a, b, c: ");
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();

        System.out.println((a + b * c)+" "+(a * b + c)+" "+(c + a / b)+" "+(a % b + c));
    }
}
