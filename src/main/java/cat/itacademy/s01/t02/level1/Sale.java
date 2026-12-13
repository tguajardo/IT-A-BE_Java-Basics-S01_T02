package cat.itacademy.s01.t02.level1;

import java.util.ArrayList;

public class Sale {

    private ArrayList<Product> products;
    private double totalPrice;

    public Sale(){
        products = new ArrayList<>();
        totalPrice = 0;
    }

    public void addProduct(Product product){
        products.add(product);
    }

    public void calculateTotal() throws EmptySaleException{
        if (products.isEmpty()){
            throw new EmptySaleException();
        }

        totalPrice = 0;

        for(Product product: products){
            totalPrice += product.getPrice();
        }
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}
