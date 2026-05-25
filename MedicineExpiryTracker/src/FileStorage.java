import java.io.*;
import java.time.LocalDate;

public class FileStorage {
    private static final String FILE = "inventory.csv";

    public static void save(Inventory inventory) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE))) {
            writer.println("name,batchNumber,quantity,expiryDate");
            for (Medicine med : inventory.getAllMedicines()) {
                writer.printf("%s,%s,%d,%s%n",
                        med.getName(), med.getBatchNumber(),
                        med.getQuantity(), med.getExpiryDate());
            }
            System.out.println("[SAVED] Inventory saved to " + FILE);
        } catch (IOException e) {
            System.out.println("[ERROR] Save failed: " + e.getMessage());
        }
    }

    public static void load(Inventory inventory) {
        File file = new File(FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE))) {
            String line = reader.readLine(); // skip header
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 4) continue;
                try {
                    String name = parts[0];
                    String batch = parts[1];
                    int qty = Integer.parseInt(parts[2]);
                    LocalDate expiry = LocalDate.parse(parts[3]);
                    inventory.addMedicine(new Medicine(name, batch, qty, expiry));
                } catch (Exception e) {
                    System.out.println("[WARN] Skipping bad entry: " + line);
                }
            }
            System.out.println("[LOADED] Inventory loaded from " + FILE);
        } catch (IOException e) {
            System.out.println("[ERROR] Load failed: " + e.getMessage());
        }
    }
}
