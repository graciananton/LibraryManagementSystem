// Represents the current customer's shopping cart.
// The cart tracks products that have been selected but not yet sold.
// It should not permanently modify the store until a sale is completed.

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Product,Integer> cart;
    public Cart() {
        cart = new HashMap<>();
    }
    public double getTotalCost(){
        // gets total cost for each item in the cart
        double totalCost = 0.0;
        for(Map.Entry<Product,Integer> entry: cart.entrySet()){
            totalCost += entry.getValue() * entry.getKey().getPrice();
        }
        return totalCost;
    }
    public void addToCart(Product product,int quantity){
        // adds product to cart if does not exist
        // updates product quantity in cart if it does exist
        for(Map.Entry<Product,Integer> entry:cart.entrySet()){
            if(entry.getKey().toString().equals(product.toString())){
                cart.replace(entry.getKey(),entry.getValue()+quantity);
                return;
            }
        }
        cart.put(product,quantity);
    }
    public void reduceProductQuantityFromCart(Product product, int reductionAmount){
        // reduces product quantity from cart
        for(Map.Entry<Product,Integer> entry:cart.entrySet()){
            if(entry.getKey().toString().equals(product.toString())){
                entry.setValue(entry.getValue()-reductionAmount);
            }
        }
    }
    public Map<Product,Integer> getCart(){
        return new HashMap<>(cart);
    }
    public Product getProductBySelectedCartPosition(int selectedCartPosition){
        // gets product by the position (non index position)
        int counter = 0;
        for(Map.Entry<Product,Integer> entry: cart.entrySet()) {
            counter = counter + 1;
            System.out.println("Counter Position"+counter);
            System.out.println("Selected Position "+selectedCartPosition);
            if (selectedCartPosition == counter) {
                System.out.println(entry.getKey());
                return entry.getKey();
            }
        }
        return null;
    }
    public void clearCart(){
        cart = new HashMap<>();
    }
}