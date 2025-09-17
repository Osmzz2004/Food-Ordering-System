package Assignment3;


public class OrderItem {
    private String orderItem;
    private double price;
    private String category;
    private int quantity;


    public OrderItem(String orderItem, double price, String category, int quantity) {
        this.orderItem = orderItem;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
      
    }


    public String getOrderItem() { 
    	return this.orderItem; 
    	}
    
    public double getPrice() { 
    	return this.price; 
    	}
    
    public String getCategory() { 
    	return this.category; }
    
    public int getQuantity() {
    	return this.quantity;
    }
   

    public void setOrderItem(String orderItem) {
    	this.orderItem = orderItem; 
    	}
    
    public void setPrice(double price) { 
    	this.price = price; 
    	}
    
    public void setCategory(String category) {
    	this.category = category;
    	}
    
    public void setQuantity(int quantity) { 
    	this.quantity = quantity; 
    	}
    }
    
