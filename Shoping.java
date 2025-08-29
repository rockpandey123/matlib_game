import java.util.Scanner;
class Shoping{
    public static void main(String args[]){
        // ORDR OF OPERATIONS [P-E-M-D-A-S]

        // double result = 3 + 4 * (7-5)/2.0;
        // System.out.println(result);

            // SHOPPING CART PROGRAM

        Scanner sc = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;

        System.out.println("What item would you like to buy?': ");
        item = sc.nextLine();

        System.out.print("What is the price for each?: ");
        price = sc.nextDouble();

        System.out.print("How many would you like?: ");
        quantity = sc.nextInt();

        total = price * quantity;

        System.out.println("\nYou have bought " + quantity + " " + item + "/s");
        System.out.println("Your total is " + currency + total);

    }
}