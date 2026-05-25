import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Inventory inventory = new Inventory();
    static AlertService alertService = new AlertService(inventory);
    static ReportGenerator reportGen = new ReportGenerator(inventory);
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   MEDICINE EXPIRY TRACKER - PHARMACY");
        System.out.println("==========================================");

        FileStorage.load(inventory); // load saved data on startup
        alertService.checkAndPrintAlerts(); // show alerts immediately

        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": addMedicine();       break;
                case "2": removeMedicine();    break;
                case "3": searchMedicine();    break;
                case "4": updateQuantity();    break;
                case "5": viewAll();           break;
                case "6": alertService.checkAndPrintAlerts(); break;
                case "7": generateReports();   break;
                case "8":
                    FileStorage.save(inventory);
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("[!] Invalid option. Try again.");
            }
        }
        sc.close();
    }

    static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Add Medicine");
        System.out.println("2. Remove Medicine");
        System.out.println("3. Search Medicine");
        System.out.println("4. Update Quantity");
        System.out.println("5. View All Stock");
        System.out.println("6. Check Expiry Alerts");
        System.out.println("7. Generate Reports");
        System.out.println("8. Save & Exit");
        System.out.print("Enter choice: ");
    }

    static void addMedicine() {
        try {
            System.out.print("Medicine name: ");
            String name = sc.nextLine().trim();
            System.out.print("Batch number: ");
            String batch = sc.nextLine().trim();
            System.out.print("Quantity: ");
            int qty = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Expiry date (YYYY-MM-DD): ");
            LocalDate expiry = LocalDate.parse(sc.nextLine().trim());

            inventory.addMedicine(new Medicine(name, batch, qty, expiry));
        } catch (DateTimeParseException e) {
            System.out.println("[ERROR] Invalid date format. Use YYYY-MM-DD.");
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid quantity. Enter a number.");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    static void removeMedicine() {
        System.out.print("Enter batch number to remove: ");
        String batch = sc.nextLine().trim();
        try {
            inventory.removeMedicine(batch);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    static void searchMedicine() {
        System.out.println("Search by: 1. Batch Number  2. Name");
        System.out.print("Choice: ");
        String opt = sc.nextLine().trim();
        try {
            if (opt.equals("1")) {
                System.out.print("Batch number: ");
                Medicine med = inventory.searchByBatch(sc.nextLine().trim());
                System.out.println("[FOUND] " + med);
            } else {
                System.out.print("Medicine name: ");
                List<Medicine> results = inventory.searchByName(sc.nextLine().trim());
                if (results.isEmpty()) System.out.println("No medicines found.");
                else results.forEach(m -> System.out.println("  " + m));
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    static void updateQuantity() {
        System.out.print("Batch number: ");
        String batch = sc.nextLine().trim();
        try {
            System.out.print("New quantity: ");
            int qty = Integer.parseInt(sc.nextLine().trim());
            inventory.updateQuantity(batch, qty);
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    static void viewAll() {
        List<Medicine> all = inventory.getAllMedicines();
        if (all.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        System.out.println("\n--- FULL INVENTORY (" + all.size() + " items) ---");
        all.forEach(m -> System.out.println("  " + m));
    }

    static void generateReports() {
        reportGen.generateFullReport("full_report.txt");
        reportGen.generateAlertReport("alert_report.txt");
    }
}
