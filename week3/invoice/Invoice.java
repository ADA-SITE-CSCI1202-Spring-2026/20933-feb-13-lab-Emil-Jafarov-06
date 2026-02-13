package week3.invoice;

public class Invoice {

    private String part_number;
    private String part_description;
    private int quantity;
    private double price;

    public Invoice(String part_number, String part_description, int quantity, double price) {
        this.part_number = part_number;
        this.part_description = part_description;
        if(quantity < 0) quantity = 0;
        this.quantity = quantity;
        if(price < 0) price = 0;
        this.price = price;
    }

    public String getPart_number(){
        return part_number;
    }

    public void setPart_number(String part_number){
        this.part_number = part_number;
    }

    public String getPart_description(){
        return part_description;
    }

    public void setPart_description(String part_description){
        this.part_description = part_description;
    }

    public int getQuantity(){
        return quantity;
    }

    public void setQuantity(int quantity){
        if(quantity < 0) quantity = 0;
        this.quantity = quantity;
    }

    public double getPrice(){
        return price;
    }

    public void setPrice(double price){
        if(price < 0) price = 0;
        this.price = price;
    }

    public double getInvoiceAmount(){
        return this.quantity * this.price;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "part_number='" + part_number + '\'' +
                ", part_description='" + part_description + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                '}';
    }
}
