package java.oot;

import java.util.UUID;

public class Product {
    private UUID id;
    private String sku;
    private String  name;
    private ProductCategory category;
    private String unit;

    public Product(UUID id, String sku, String name, ProductCategory category, String unit) {
        this.id = id;
        this.sku = sku;
        this.name = name;
        this.category = category;

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}
