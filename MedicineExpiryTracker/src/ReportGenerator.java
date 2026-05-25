import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.List;

public class ReportGenerator {
    private Inventory inventory;

    public ReportGenerator(Inventory inventory) {
        this.inventory = inventory;
    }

    public void generateFullReport(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("MEDICINE EXPIRY TRACKER - FULL INVENTORY REPORT");
            writer.println("Generated on: " + LocalDate.now());
            writer.println("=".repeat(70));
            writer.printf("%-25s | %-12s | %-8s | %s%n", "Medicine", "Batch", "Qty", "Expiry Date");
            writer.println("-".repeat(70));

            for (Medicine med : inventory.getAllMedicines()) {
                String status = med.isExpired() ? "[EXPIRED]"
                        : med.isExpiringSoon(30) ? "[EXPIRING SOON]" : "[OK]";
                writer.printf("%-25s | %-12s | %-8d | %-12s %s%n",
                        med.getName(), med.getBatchNumber(),
                        med.getQuantity(), med.getExpiryDate(), status);
            }

            writer.println("=".repeat(70));
            writer.println("Total medicines: " + inventory.getTotalMedicines());
            writer.println("Expired:         " + inventory.getExpired().size());
            writer.println("Expiring soon:   " + inventory.getExpiringSoon(30).size());

            System.out.println("[REPORT] Saved to " + filename);
        } catch (IOException e) {
            System.out.println("[ERROR] Could not write report: " + e.getMessage());
        }
    }

    public void generateAlertReport(String filename) {
        List<Medicine> expiringSoon = inventory.getExpiringSoon(30);
        List<Medicine> expired = inventory.getExpired();

        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("MEDICINE EXPIRY TRACKER - ALERT REPORT");
            writer.println("Generated on: " + LocalDate.now());
            writer.println("=".repeat(70));

            writer.println("\n[EXPIRED]");
            if (expired.isEmpty()) {
                writer.println("  None");
            } else {
                for (Medicine med : expired) writer.println("  " + med);
            }

            writer.println("\n[EXPIRING WITHIN 30 DAYS]");
            if (expiringSoon.isEmpty()) {
                writer.println("  None");
            } else {
                for (Medicine med : expiringSoon) writer.println("  " + med);
            }

            System.out.println("[REPORT] Alert report saved to " + filename);
        } catch (IOException e) {
            System.out.println("[ERROR] Could not write alert report: " + e.getMessage());
        }
    }
}
