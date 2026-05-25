import java.time.LocalDate;

public class Medicine {
    private String name;
    private String batchNumber;
    private int quantity;
    private LocalDate expiryDate;

    public Medicine(String name, String batchNumber, int quantity, LocalDate expiryDate) {
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative.");
        this.name = name;
        this.batchNumber = batchNumber;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public String getName()        { return name; }
    public String getBatchNumber() { return batchNumber; }
    public int getQuantity()       { return quantity; }
    public LocalDate getExpiryDate() { return expiryDate; }

    public void setQuantity(int quantity) {
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative.");
        this.quantity = quantity;
    }

    public boolean isExpired() {
        return LocalDate.now().isAfter(expiryDate);
    }

    public boolean isExpiringSoon(int daysThreshold) {
        LocalDate threshold = LocalDate.now().plusDays(daysThreshold);
        return !isExpired() && (expiryDate.isBefore(threshold) || expiryDate.isEqual(threshold));
    }

    @Override
    public String toString() {
        return String.format("%-25s | Batch: %-10s | Qty: %-5d | Expiry: %s",
                name, batchNumber, quantity, expiryDate);
    }
}
