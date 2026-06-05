package java.oot;

import java.util.UUID;

public class RequestItem {
    private UUID id;
    private Product product;
    private CustomerRequest customerRequest;
    private int quantity;

    public  RequestItem(UUID id, Product product, CustomerRequest customerRequest, int quantity) {
        this.id = id;
        this.product = product;
        this.customerRequest = customerRequest;
        this.quantity = quantity;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public CustomerRequest getCustomerRequest() {
        return customerRequest;
    }

    public void setCustomerRequest(CustomerRequest customerRequest) {
        this.customerRequest = customerRequest;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
