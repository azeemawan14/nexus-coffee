
package academy.nit.coffee;

/**
 * Nexus Coffee - Business Logic
 * Prices are stored in cents to avoid floating-point errors.
 */
public final class CoffeeOrder {

    private CoffeeOrder() { }

    // Return the price of each coffee in cents
    public static int unitPriceCents(String drink) {

        if (drink == null) {
            throw new IllegalArgumentException("Drink is required");
        }

        switch (drink) {
            case "Latte":
                return 450;

            case "Cappuccino":
                return 475;

            case "Espresso":
                return 300;

            case "Mocha":
                return 525;

            default:
                throw new IllegalArgumentException("Unknown drink");
        }
    }

    // Calculate the total price
    public static int totalCents(String drink, int quantity) {

        if (quantity < 1 || quantity > 50) {
            throw new IllegalArgumentException(
                "Quantity must be between 1 and 50"
            );
        }

        return Math.multiplyExact(
            unitPriceCents(drink), quantity
        );
    }
}
