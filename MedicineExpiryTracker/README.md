# 💊 Medicine Expiry Tracker

A **console-based pharmacy inventory management system** built in **Core Java**, demonstrating OOP design, Java Collections, File I/O, and Exception Handling.

---

## 🚀 Features

- ➕ Add, remove, and search medicines by name or batch number
- 📦 Update stock quantities with validation
- ⚠️ Auto-flag medicines expiring within 30 days
- 🚨 Detect and list already-expired medicines
- 💾 Persist inventory to CSV (`inventory.csv`) — data survives restarts
- 📄 Generate full inventory report + alert report as `.txt` files
- 🛡️ Robust exception handling for invalid input, duplicate batches, negative stock

---

## 🏗️ Project Structure

```
MedicineExpiryTracker/
└── src/
    ├── Main.java             # Menu-driven console UI & entry point
    ├── Medicine.java         # Medicine entity class (OOP)
    ├── Inventory.java        # Stock management using HashMap & ArrayList
    ├── AlertService.java     # Expiry alert logic
    ├── ReportGenerator.java  # File I/O report generation
    └── FileStorage.java      # CSV persistence (save/load)
```

---

## 🧠 Java Concepts Used

| Concept | Where Used |
|---|---|
| OOP (Encapsulation, Abstraction) | `Medicine`, `Inventory`, `AlertService`, `ReportGenerator` classes |
| Collections Framework | `HashMap<String, Medicine>`, `ArrayList<Medicine>` in `Inventory` |
| Exception Handling | Custom exceptions for invalid dates, duplicate batches, negative stock |
| File I/O | CSV read/write in `FileStorage`, report generation in `ReportGenerator` |
| LocalDate API | Expiry date comparison and threshold logic |
| Interfaces / Separation of Concerns | Each class has a single responsibility |

---

## ▶️ How to Run

### Using Terminal

```bash
# Navigate to src folder
cd MedicineExpiryTracker/src

# Compile all files
javac *.java

# Run
java Main
```

### Sample Interaction

```
==========================================
   MEDICINE EXPIRY TRACKER - PHARMACY
==========================================
[LOADED] Inventory loaded from inventory.csv

--- MENU ---
1. Add Medicine
2. Remove Medicine
3. Search Medicine
4. Update Quantity
5. View All Stock
6. Check Expiry Alerts
7. Generate Reports
8. Save & Exit
Enter choice: 1

Medicine name: Paracetamol
Batch number: PCM-001
Quantity: 200
Expiry date (YYYY-MM-DD): 2025-06-10
[ADDED] Paracetamol (Batch: PCM-001)
```

---

## 📋 Requirements

- Java 8 or higher (uses `java.time.LocalDate`)
- No external libraries — pure Core Java

---

## 👨‍💻 Author

**Kumar Harshit**  
B.E. Electronics Engineering – VLSI Design & Technology  
Nitte Meenakshi Institute of Technology, Bengaluru  
[GitHub](https://github.com/harshit13-tech) | [LinkedIn](https://linkedin.com/in/kumar-harshit-296973323)
