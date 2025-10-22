public class ShoppingCart01 {
    public static void main(String[] args) {

        String custName = "Juan Pingui";
        String itemDesc = "Camiseta";
        double price = 5.50;
        double tax = 0.15;
        int quantity = 1;
        double totalPrice = (price * quantity + ((price * quantity)* tax));
        String message;

        message = (custName + " wants to purchase " + quantity + " " + itemDesc);
        System.out.println(message);
        System.out.println(totalPrice);


        
        
        
        
        // Assign the message variable 
        
        
        // Print and run the code
        
    }
}
