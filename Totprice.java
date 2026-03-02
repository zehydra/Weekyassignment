import java.util.Scanner;
public class Totprice {
    public static void main(String[] args){
        int quantity;
        double price_item, total;

        Scanner sc = new Scanner(System.in);

        System.out.print("enter the quantity of the items: ");
        quantity = sc.nextInt();

        System.out.print("enter the price of the item: ");
        price_item = sc.nextDouble();

        total=quantity*price_item;

        System.out.println("The total purchase price is INR "+total+" if the quantity "+quantity+" and unit price is INR "+price_item);
    }
}
