package java.oot;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class StockMovement {
    private UUID id;
    private LocalDateTime createdAt;
    private int quantity;
    private MovementType type;
    private Employee employee;
    private InventoryItem inventoryItem;

    public StockMovement(UUID id, LocalDateTime createdAt, int quantity, MovementType type, Employee employee, InventoryItem inventoryItem) {
        this.id = id;
        this.createdAt = createdAt;
        this.quantity = quantity;
        this.type = type;
        this.employee = employee;
        this.inventoryItem = inventoryItem;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public MovementType getType() {
        return type;
    }

    public void setType(MovementType type) {
        this.type = type;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public InventoryItem getInventoryItem() {
        return inventoryItem;
    }

    public void setInventoryItem(InventoryItem inventoryItem) {
        this.inventoryItem = inventoryItem;
    }
}
