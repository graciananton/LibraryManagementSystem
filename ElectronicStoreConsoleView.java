import java.util.Map;
import java.util.Scanner;

public class ElectronicStoreConsoleView implements ElectronicStoreView {

    private Scanner scanner;

    public ElectronicStoreConsoleView() {
        scanner = new Scanner(System.in);
    }

    @Override
    public void update(ElectronicStore store, Cart cart, int selectedStockIndex) {
        // displays the store stock, cart contents, and store statistics at the beginning of every loop
        System.out.println("\n"+store.getName());
        System.out.println("\n----------------------------------");
        System.out.println("\nSales: "+store.getSales());
        System.out.println("\nRevenue: "+store.getRevenue());

        System.out.println(String.format("\n$ / Sale: %f \n\n\n", store.getAverageDollarsPerSale()));

        // TODO: Display store stock, cart contents, and store statistics
        displayStoreStock(store,selectedStockIndex);
        displayCartContents(cart);
        displayStoreStatistics(store);
    }
    public void displayStoreStatistics(ElectronicStore store){
        // displays the most popular products
        System.out.println("Most Popular Items:");
        for(int i = 0;i<store.getMostPopularProducts().size();i++){
            System.out.println(String.format("\n%d. %s (%d sold) \n",(i+1),store.getMostPopularProducts().get(i).toString(),store.getMostPopularProducts().get(i).getSoldQuantity()));
        }
    }
    @Override
    public void displayStoreStock(ElectronicStore store, int selectedStockIndex){
        // displays all the store stock and -> to the selectedStockItem
        if(!store.getStock().isEmpty()){
            System.out.println("Store Stock");
        }
        for(int i = 0;i<store.getStock().size();i++){
            if(selectedStockIndex == i){
                System.out.println(
                        String.format(
                                "->  %d. %s (%d in stock) \n",
                                (i+1),
                                store.getStock().get(i).toString(),
                                store.getStock().get(i).getStockQuantity()
                        )
                );
            }
            else{
                System.out.println(
                        String.format(
                                "    %d. %s (%d in stock) \n",
                                (i+1),
                                store.getStock().get(i).toString(),
                                store.getStock().get(i).getStockQuantity()
                        )
                );

            }
        }
    }
    public void displayCartContents(Cart cart){
        // displays the contents in the cart
        System.out.println(String.format("Current Cart ($%.2f): \n", cart.getTotalCost()));
        if(cart.getCart().isEmpty()){
            System.out.println("\n(empty)\n\n\n");
        }
        int counter = 0;
        for (Map.Entry<Product, Integer> entry : cart.getCart().entrySet()) {
            counter += 1;
            Product p = entry.getKey();
            int quantity = entry.getValue();

            System.out.println(counter + ". "+quantity + " x " + p);
        }
        System.out.println("\n");
    }

    @Override
    public void displayMenu() {
        // displays the menu
        System.out.println("\n\n\nMenu:\n");
        System.out.println("1. View Store Stock\n");
        System.out.println("2. Select Product\n");
        System.out.println("3. Add Selected Product to Cart\n");
        System.out.println("4. Remove Product from Cart\n");
        System.out.println("5. Complete Sale\n");
        System.out.println("6. Reset Store\n");
        System.out.println("7. Quit\n");
    }

    @Override
    public int promptMenuChoice() {
        return promptInt("\nEnter choice: ", 1, 7);
    }

    @Override
    public String promptString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    @Override
    public int promptInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max)
                    return value;
                System.out.println("\nPlease enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("\nPlease enter a valid integer.");
            }
        }
    }

    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }
}