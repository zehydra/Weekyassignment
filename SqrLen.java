import java.util.Scanner;
public class SqrLen {
    public static void main(String[] args){
        Double per, side;

        Scanner sc = new Scanner(System.in);

        System.out.print("enter the perimeter: ");
        per = sc.nextDouble();

        side = per/4;

        System.out.println("length of the side "+side+" whose perimeter is "+per);
    }
}
