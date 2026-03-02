import java.util.Scanner;
public class Areat {
    public static void main(String[] args){
        double base, height;
        double area_cm, area_inch;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the base of triangle in cm: ");
        base=input.nextDouble();
        System.out.print("enter the height of the triangle in cm:");
        height=input.nextDouble();

        area_cm=0.5*height*base;
        area_inch = area_cm / (2.54 * 2.54);
        System.out.println("the area of triangle in sq inch and sq cm is: "+area_inch+" ,"+area_cm);
    }
}
