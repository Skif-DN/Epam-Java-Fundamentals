package java.oot;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Warehouse {
    private UUID id;
    private String name;
    private String address;
    private List<StorageLocation> storageLocations = new ArrayList<StorageLocation>();

    public Warehouse(UUID id, String name, String address, List<StorageLocation> storageLocations) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.storageLocations = storageLocations;
    }

    public void addStorageLocation(StorageLocation location) {
        storageLocations.add(location);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<StorageLocation> getStorageLocations() {
        return storageLocations;
    }

    public void setStorageLocations(List<StorageLocation> storageLocations) {
        this.storageLocations = storageLocations;
    }
}
