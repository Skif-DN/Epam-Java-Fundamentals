package java.oot;

import java.util.UUID;

public class InventoryItem {
    private UUID id;
    private Product product;
    private StorageLocation storageLocation;
    private int quantity;

    public InventoryItem(UUID id, Product product, StorageLocation storageLocation, int quantity) {
        this.id = id;
        this.product = product;
        this.storageLocation = storageLocation;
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

    public StorageLocation getStorageLocation() {
        return storageLocation;
    }

    public void setStorageLocation(StorageLocation storageLocation) {
        this.storageLocation = storageLocation;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
