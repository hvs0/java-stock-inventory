import java.util.Scanner;

/**
 * Interactive console front end for {@link Inventory}.
 */
public class Main {

    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Scanner in = new Scanner(System.in);
        System.out.println("Stock inventory");
        while (true) {
            System.out.println("\n1) Add stock  2) Remove stock  3) Show stock  4) Reorder report  5) Quit");
            System.out.print("Choose: ");
            String choice = in.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> {
                        String name = ask(in, "Product name: ");
                        int qty = Integer.parseInt(ask(in, "Quantity to add: "));
                        int level = Integer.parseInt(ask(in, "Reorder level (used for new products): "));
                        inventory.addStock(name, qty, level);
                    }
                    case "2" -> {
                        String name = ask(in, "Product name: ");
                        int qty = Integer.parseInt(ask(in, "Quantity to remove: "));
                        inventory.removeStock(name, qty);
                    }
                    case "3" -> inventory.all().forEach(i ->
                            System.out.printf("%-20s %5d%n", i.getName(), i.getQuantity()));
                    case "4" -> {
                        System.out.println("Products to reorder:");
                        for (Inventory.Item i : inventory.all()) {
                            if (i.needsReorder()) {
                                System.out.printf("%-20s %5d (level %d)%n",
                                        i.getName(), i.getQuantity(), i.getReorderLevel());
                            }
                        }
                    }
                    case "5" -> {
                        System.out.println("Goodbye.");
                        return;
                    }
                    default -> System.out.println("Unknown option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter a whole number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static String ask(Scanner in, String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }
}
