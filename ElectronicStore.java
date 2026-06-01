//Class representing an electronic store
//Has an array of products that represent the items the store can sell

import java.util.*;

public class ElectronicStore {
    private int curProducts;
    private String name;
    List<Product> stock;
    private int sales;
    private double revenue;
    private double averageDollarsPerSale;
    private List<Product> mostPopularProducts;
    public ElectronicStore(String initName) {
        name = initName;
        stock = new ArrayList<>();
        curProducts = 0;
        sales = 0;
        revenue = 0.0;
        averageDollarsPerSale = 0.0;
        mostPopularProducts = new ArrayList<>();
    }
    public double getAverageDollarsPerSale(){
        return averageDollarsPerSale;
    }
    public void completeSale(Map<Product,Integer> cart){
        // finish a sale by updating quantity, average dollars per sale, number of sales, and revenue
        for(Map.Entry<Product,Integer> entry:cart.entrySet()){
            int quantity = entry.getValue();
            Product product = entry.getKey();
            product.setSoldQuantity(product.getSoldQuantity()+quantity);
            revenue += quantity * product.getPrice();
        }
        this.updateMostPopularProducts();
        this.sales += 1;
        this.averageDollarsPerSale = revenue/sales;
    }
    public void updateMostPopularProducts(){
        // updat the most popular products from the current stock
        List<Product> stockTemp = new ArrayList<>(stock);
        stockTemp.sort((a, b) -> b.getSoldQuantity() - a.getSoldQuantity());
        mostPopularProducts.clear();
        mostPopularProducts.addAll(stockTemp.subList(0,3));
        //System.out.println(mostPopularProducts.get(0).getStockQuantity());
    }
    public List<Product> getMostPopularProducts(){
        return new ArrayList<>(mostPopularProducts);
    }
    public String getName() {
        return name;
    }
    public int getSales(){return sales;}
    public double getRevenue(){return revenue;}
    public List<Product> getStock(){
        return new ArrayList<>(stock);
    }
    public Product getProductBySelectedStockIndex(int selectedStockIndex){
        return stock.get(selectedStockIndex);
    }
    //Adds a product and returns true if there is space in the array
    //Returns false otherwise
    public boolean addProduct(Product newProduct) {
         if(newProduct != null){
             stock.add(newProduct);
             return true;
         }
         return false;
    }
    // creates a new store object
    public static ElectronicStore createStore() {
        ElectronicStore store1 = new ElectronicStore("Watts Up Electronics");
        Desktop d1 = new Desktop(100, 10, 3.0, 16, false, 250, "Compact");
        Desktop d2 = new Desktop(200, 10, 4.0, 32, true, 500, "Server");
        Laptop l1 = new Laptop(150, 10, 2.5, 16, true, 250, 15);
        Laptop l2 = new Laptop(250, 10, 3.5, 24, true, 500, 16);
        Fridge f1 = new Fridge(500, 10, 250, "White", "Sub Zero", false);
        Fridge f2 = new Fridge(750, 10, 125, "Stainless Steel", "Sub Zero", true);
        ToasterOven t1 = new ToasterOven(25, 10, 50, "Black", "Danby", false);
        ToasterOven t2 = new ToasterOven(75, 10, 50, "Silver", "Toasty", true);
        store1.addProduct(d1);
        store1.addProduct(d2);
        store1.addProduct(l1);
        store1.addProduct(l2);
        store1.addProduct(f1);
        store1.addProduct(f2);
        store1.addProduct(t1);
        store1.addProduct(t2);
        return store1;
    }
} 