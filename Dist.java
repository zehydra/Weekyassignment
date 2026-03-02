import java.util.Scanner;
public class Dist {
    public static void main(String[] args){
        double mile, yards, feet;
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the distance in feet: ");
        feet = sc.nextDouble();

        yards=feet/3;
        mile=feet/(1760*3);

        System.out.println("the distance in yards and miles is :"+yards+" "+mile);
    }
}
