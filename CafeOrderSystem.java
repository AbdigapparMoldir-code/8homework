public class CafeOrderSystem {
    public static void main(String[] args) {
        Beverage order1 = new Espresso();
        order1 = new Milk(order1);
        order1 = new Sugar(order1);
        order1 = new WhippedCream(order1);

        System.out.println("Order 1: " + order1.getDescription());
        System.out.println("Total cost: " + order1.getCost() + " ₸");

        System.out.println("-");

        Beverage order2 = new Latte();
        order2 = new Caramel(order2);
        order2 = new WhippedCream(order2);

        System.out.println("Order 2: " + order2.getDescription());
        System.out.println("Total cost: " + order2.getCost() + " ₸");

        System.out.println("-");

        Beverage order3 = new Tea();
        order3 = new Sugar(order3);
        order3 = new Milk(order3);

        System.out.println("Order 3: " + order3.getDescription());
        System.out.println("Total cost: " + order3.getCost() + " ₸");
    }
}