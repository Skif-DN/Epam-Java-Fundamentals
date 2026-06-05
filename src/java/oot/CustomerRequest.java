package java.oot;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CustomerRequest {
    private UUID id;
    private String requestNumber;
    private RequestStatus status;
    private LocalDateTime createdAt;
    private Customer customer;
    private List<RequestItem> requestItems =  new ArrayList<>();

    public CustomerRequest(UUID id, String requestNumber, RequestStatus status, LocalDateTime createAt, Customer customer,  List<RequestItem> requestItems) {
        this.id = id;
        this.requestNumber = requestNumber;
        this.status = status;
        this.createdAt = createAt;
        this.customer = customer;
        this.requestItems = requestItems;
    }

    public void addItem(RequestItem requestItem) {
        requestItems.add(requestItem);
    }

    public void complete() {
        status = RequestStatus.COMPLETED;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getRequestNumber() {
        return requestNumber;
    }

    public void setRequestNumber(String requestNumber) {
        this.requestNumber = requestNumber;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<RequestItem> getRequestItems() {
        return requestItems;
    }

    public void setRequestItems(List<RequestItem> requestItems) {
        this.requestItems = requestItems;
    }
}
