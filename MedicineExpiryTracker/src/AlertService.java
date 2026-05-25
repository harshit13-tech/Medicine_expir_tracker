import java.util.List;

public class AlertService {
    private static final int DEFAULT_THRESHOLD_DAYS = 30;
    private Inventory inventory;

    public AlertService(Inventory inventory) {
        this.inventory = inventory;
    }

    public void checkAndPrintAlerts() {
        List<Medicine> expiringSoon = inventory.getExpiringSoon(DEFAULT_THRESHOLD_DAYS);
        List<Medicine> expired = inventory.getExpired();

        System.out.println("\n==============================");
        System.out.println("       ALERT SUMMARY");
        System.out.println("==============================");

        if (expired.isEmpty() && expiringSoon.isEmpty()) {
            System.out.println("All medicines are within safe expiry range.");
            return;
        }

        if (!expired.isEmpty()) {
            System.out.println("\n[!] EXPIRED MEDICINES (" + expired.size() + "):");
            for (Medicine med : expired) {
                System.out.println("    " + med);
            }
        }

        if (!expiringSoon.isEmpty()) {
            System.out.println("\n[!] EXPIRING WITHIN " + DEFAULT_THRESHOLD_DAYS + " DAYS (" + expiringSoon.size() + "):");
            for (Medicine med : expiringSoon) {
                System.out.println("    " + med);
            }
        }
        System.out.println("==============================\n");
    }
}
