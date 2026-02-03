import java.util.Scanner;

public class cakeOrder extends Bakery{
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);

        /*System.out.println("Birtday Cake's Detail");
        System.out.println("Enter a message in cake");
        String message = scanner.nextLine();
        System.out.println("Enter a flavor");
        String flavor = scanner.nextLine();
        System.out.println("How many pound");
        double pound = scanner.nextDouble();

        BirhtdayCake order1 = new BirhtdayCake(message,pound,flavor,350);

        //no.3
        System.out.println(order1);

        System.out.println("Cup cake's Details");
        System.out.println("Enter a flavor :");
        String cup_flavor = scanner.next();
        System.out.println("How many piece: ");
        int piece = scanner.nextInt();

        Cupcake order2 = new Cupcake(piece,flavor,65);

        System.out.println("Total priec + " +
                (order1.getUntilPrice()*pound + order2.getUntilPrice()*piece));*/

        //cc
        System.out.println("Choux Cream Details");
        System.out.print("Enter a flavor : ");
        String cream_flavor = scanner.next();
        System.out.print("Enter Topping : ");
        String topping = scanner.next();
        System.out.print("How many piece : ");
        int Cream_picec = scanner.nextInt();

        ChouxCream order3 = new ChouxCream(Cream_picec,cream_flavor,50);
        System.out.println(order3);

        System.out.println("Choux Craem + " + topping +
                "Total price " + order3.calculateTotalPrice());



    }
}
