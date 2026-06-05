package java.oot;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GoodsReceipt {
    private UUID id;
    private String receiptNumber;
    private LocalDateTime receiptDate;
    private Employee employee;
    private List<GoodsReceiptItem> items = new ArrayList<>();

    public GoodsReceipt(UUID id, String receiptNumber, LocalDateTime receiptDate, Employee employee, List<GoodsReceiptItem> items) {
        this.id = id;
        this.receiptNumber = receiptNumber;
        this.receiptDate = receiptDate;
        this.employee = employee;
        this.items = items;
    }

    public void addItem(GoodsReceiptItem item) {
        items.add(item);
    }

    public void removeItem(GoodsReceiptItem item) {
        items.remove(item);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getReceiptNumber() {
        return receiptNumber;
    }

    public void setReceiptNumber(String receiptNumber) {
        this.receiptNumber = receiptNumber;
    }

    public LocalDateTime getReceiptDate() {
        return receiptDate;
    }

    public void setReceiptDate(LocalDateTime receiptDate) {
        this.receiptDate = receiptDate;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public List<GoodsReceiptItem> getItems() {
        return items;
    }

    public void setItems(List<GoodsReceiptItem> items) {
        this.items = items;
    }
}
