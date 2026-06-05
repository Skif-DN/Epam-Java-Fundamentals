package java.oot;

import java.util.UUID;

public class StorageLocation {
    private UUID id;
    private String code;
    private StorageType type;
    private int capacity;

    public  StorageLocation(UUID id, String code, StorageType type, int capacity) {
        this.id = id;
        this.code = code;
        this.type = type;
        this.capacity = capacity;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public StorageType getType() {
        return type;
    }

    public void setType(StorageType type) {
        this.type = type;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
