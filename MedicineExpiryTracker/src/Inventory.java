import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {
    // batchNumber -> Medicine
    private Map<String, Medicine> stock = new HashMap<>();

    public void addMedicine(Medicine medicine) {
        if (stock.containsKey(medicine.getBatchNumber())) {
            throw new IllegalArgumentException("Batch number already exists: " + medicine.getBatchNumber());
        }
        stock.put(medicine.getBatchNumber(), medicine);
        System.out.println("[ADDED] " + medicine.getName() + " (Batch: " + medicine.getBatchNumber() + ")");
    }

    public void removeMedicine(String batchNumber) {
        Medicine removed = stock.remove(batchNumber);
        if (removed == null) throw new IllegalArgumentException("Batch not found: " + batchNumber);
        System.out.println("[REMOVED] " + removed.getName() + " (Batch: " + batchNumber + ")");
    }

    public Medicine searchByBatch(String batchNumber) {
        Medicine med = stock.get(batchNumber);
        if (med == null) throw new IllegalArgumentException("Batch not found: " + batchNumber);
        return med;
    }

    public List<Medicine> searchByName(String name) {
        List<Medicine> results = new ArrayList<>();
        for (Medicine med : stock.values()) {
            if (med.getName().equalsIgnoreCase(name)) results.add(med);
        }
        return results;
    }

    public void updateQuantity(String batchNumber, int newQty) {
        Medicine med = searchByBatch(batchNumber);
        med.setQuantity(newQty);
        System.out.println("[UPDATED] " + med.getName() + " quantity -> " + newQty);
    }

    public List<Medicine> getAllMedicines() {
        return new ArrayList<>(stock.values());
    }

    public List<Medicine> getExpiringSoon(int days) {
        List<Medicine> alerts = new ArrayList<>();
        for (Medicine med : stock.values()) {
            if (med.isExpiringSoon(days)) alerts.add(med);
        }
        return alerts;
    }

    public List<Medicine> getExpired() {
        List<Medicine> expired = new ArrayList<>();
        for (Medicine med : stock.values()) {
            if (med.isExpired()) expired.add(med);
        }
        return expired;
    }

    public int getTotalMedicines() { return stock.size(); }
}
