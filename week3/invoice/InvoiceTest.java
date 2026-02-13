package week3.invoice;

public class InvoiceTest {

    public static void main() {

        Invoice invoice =
                new Invoice("abcdefg", "Intel® Core™ i9-11900K Processor", 2, 629);

        System.out.println(invoice);
        System.out.println("Invoice Amount: " + invoice.getInvoiceAmount());

        invoice.setPrice(700);
        System.out.println("Invoice Price: " + invoice.getPrice());
        invoice.setQuantity(-1);
        System.out.println(invoice.getQuantity());
        System.out.println("Invoice Quantity: " + invoice.getQuantity());
        System.out.println("Invoice Amount: " + invoice.getInvoiceAmount());

    }

}
