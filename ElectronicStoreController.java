import java.util.Map;

public class ElectronicStoreController {

    private ElectronicStore store;
    private Cart cart;
    private ElectronicStoreView view;
    private int selectedStockIndex;
    public ElectronicStoreController(ElectronicStore store, Cart cart, ElectronicStoreView view) {
        this.store = store;
        this.cart = cart;
        this.view = view;
        selectedStockIndex = 0;
    }
    public void start() {
        // displays the menu choices and collect input/output
        while(true) {
            store.updateMostPopularProducts();
            view.update(store,cart,selectedStockIndex);
            view.displayMenu();
            int menuChoice = view.promptMenuChoice();
            if (menuChoice == 1) {
                continue;
            }
            else if (menuChoice == 2) {
                selectedStockIndex = view.promptInt("\nWhich product do you want to select?", 1,store.getStock().size())-1;
            }
            else if(menuChoice == 3){
                Product selectedProduct = store.getProductBySelectedStockIndex(selectedStockIndex);
                if(selectedProduct.getStockQuantity() > 0){
                    selectedProduct.setStockQuantity(selectedProduct.getStockQuantity()-1);
                    cart.addToCart(selectedProduct,1);
                }
                else{
                    view.showMessage("\nProduct stock quantity is 0. Cannot add to cart");
                }
            }
            else if(menuChoice == 4){
                if(cart.getCart().isEmpty()){
                    view.showMessage("\nCart is empty, cannot remove items");
                }
                else{
                    int selectedCartPosition = view.promptInt("\nWhich cart item do you want to remove?", 1,cart.getCart().size());
                    Product selectedCartProduct = cart.getProductBySelectedCartPosition(selectedCartPosition);

                    selectedCartProduct.setStockQuantity(selectedCartProduct.getStockQuantity()+1);
                    cart.reduceProductQuantityFromCart(selectedCartProduct,1);
                }
            }
            else if(menuChoice == 5){
                store.completeSale(cart.getCart());
                cart.clearCart();
            }
            else if(menuChoice == 6){
                System.out.println("choose option 6");
                selectedStockIndex = 0;
                store = ElectronicStore.createStore();
                cart.clearCart();

            }
            else if (menuChoice == 7) {
                break;
            }
            else{
                view.showMessage("Invalid choice, choose options between 1 and 7");
            }
        }
    }
}