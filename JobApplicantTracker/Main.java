import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Applicant> applicants = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int idCounter = 1;

    public static void main(String[] args) {
        int choice;

        System.out.println("==========================================");
        System.out.println("       WELCOME TO JOB APPLICANT TRACKER  ");
        System.out.println("==========================================");

        do {
            showMenu();
            System.out.print("Enter your choice: ");
            choice = getIntInput();

            switch (choice) {
                case 1: addApplicant(); break;
                case 2: updateStatus(); break;
                case 3: viewAll(); break;
                case 4: searchApplicant(); break;
                case 5: filterByStatus(); break;
                case 6: deleteApplicant(); break;
                case 7: viewSummary(); break;
                case 0:
                    System.out.println("\nThank you for using Job Applicant Tracker. Goodbye!");
                    break;
                default:
                    System.out.println("\n[!] Invalid choice. Please try again.");
            }

        } while (choice != 0);
    }

    // ─── MENU ───────────────────────────────────────────────
    static void showMenu() {
        System.out.println("\n==========================================");
        System.out.println("            JOB APPLICANT TRACKER        ");
        System.out.println("==========================================");
        System.out.println(" [1] Add New Applicant");
        System.out.println(" [2] Update Applicant Status");
        System.out.println(" [3] View All Applicants");
        System.out.println(" [4] Search Applicant");
        System.out.println(" [5] Filter by Status");
        System.out.println(" [6] Delete Applicant");
        System.out.println(" [7] View Summary Report");
        System.out.println(" [0] Exit");
        System.out.println("==========================================");
    }

    // ─── 1. ADD APPLICANT ────────────────────────────────────
    static void addApplicant() {
        System.out.println("\n===== ADD NEW APPLICANT =====");

        System.out.print("Full Name       : ");
        String name = sc.nextLine().trim();

        System.out.print("Position Applied: ");
        String position = sc.nextLine().trim();

        System.out.print("Date Applied (e.g. 2024-01-15): ");
        String date = sc.nextLine().trim();

        if (name.isEmpty() || position.isEmpty() || date.isEmpty()) {
            System.out.println("[!] All fields are required. Applicant not added.");
            return;
        }

        Applicant newApplicant = new Applicant(idCounter++, name, position, date);
        applicants.add(newApplicant);

        System.out.println("\n[✓] Applicant added successfully!");
        System.out.println("    ID     : " + newApplicant.getId());
        System.out.println("    Name   : " + newApplicant.getName());
        System.out.println("    Status : " + newApplicant.getStatus());
    }

    // ─── 2. UPDATE STATUS ────────────────────────────────────
    static void updateStatus() {
        System.out.println("\n===== UPDATE APPLICANT STATUS =====");

        if (applicants.isEmpty()) {
            System.out.println("[!] No applicants found.");
            return;
        }

        System.out.print("Enter Applicant ID to update: ");
        int id = getIntInput();

        Applicant found = findById(id);
        if (found == null) {
            System.out.println("[!] Applicant with ID " + id + " not found.");
            return;
        }

        System.out.println("\nApplicant : " + found.getName());
        System.out.println("Current Status: " + found.getStatus());
        System.out.println("\nSelect New Status:");
        System.out.println(" [1] Applied");
        System.out.println(" [2] Interviewed");
        System.out.println(" [3] Hired");
        System.out.println(" [4] Rejected");
        System.out.print("Choice: ");
        int statusChoice = getIntInput();

        String newStatus;
        switch (statusChoice) {
            case 1: newStatus = "Applied"; break;
            case 2: newStatus = "Interviewed"; break;
            case 3: newStatus = "Hired"; break;
            case 4: newStatus = "Rejected"; break;
            default:
                System.out.println("[!] Invalid status choice.");
                return;
        }

        System.out.print("Add notes (press Enter to skip): ");
        String notes = sc.nextLine().trim();

        found.setStatus(newStatus);
        if (!notes.isEmpty()) found.setNotes(notes);

        System.out.println("\n[✓] Status updated to: " + newStatus);
    }

    // ─── 3. VIEW ALL ─────────────────────────────────────────
    static void viewAll() {
        System.out.println("\n===== ALL APPLICANTS =====");

        if (applicants.isEmpty()) {
            System.out.println("[!] No applicants on record.");
            return;
        }

        printTableHeader();
        for (Applicant a : applicants) {
            a.displayRow();
        }
        printTableFooter();
        System.out.println("Total Applicants: " + applicants.size());
    }

    // ─── 4. SEARCH ───────────────────────────────────────────
    static void searchApplicant() {
        System.out.println("\n===== SEARCH APPLICANT =====");
        System.out.print("Enter name or position to search: ");
        String keyword = sc.nextLine().trim().toLowerCase();

        ArrayList<Applicant> results = new ArrayList<>();
        for (Applicant a : applicants) {
            if (a.getName().toLowerCase().contains(keyword) ||
                a.getPosition().toLowerCase().contains(keyword)) {
                results.add(a);
            }
        }

        if (results.isEmpty()) {
            System.out.println("[!] No results found for: " + keyword);
        } else {
            System.out.println("\nSearch Results for: \"" + keyword + "\"");
            printTableHeader();
            for (Applicant a : results) {
                a.displayRow();
            }
            printTableFooter();
            System.out.println("Found: " + results.size() + " applicant(s)");
        }
    }

    // ─── 5. FILTER BY STATUS ─────────────────────────────────
    static void filterByStatus() {
        System.out.println("\n===== FILTER BY STATUS =====");
        System.out.println(" [1] Applied");
        System.out.println(" [2] Interviewed");
        System.out.println(" [3] Hired");
        System.out.println(" [4] Rejected");
        System.out.print("Choice: ");
        int choice = getIntInput();

        String filterStatus;
        switch (choice) {
            case 1: filterStatus = "Applied"; break;
            case 2: filterStatus = "Interviewed"; break;
            case 3: filterStatus = "Hired"; break;
            case 4: filterStatus = "Rejected"; break;
            default:
                System.out.println("[!] Invalid choice.");
                return;
        }

        ArrayList<Applicant> filtered = new ArrayList<>();
        for (Applicant a : applicants) {
            if (a.getStatus().equalsIgnoreCase(filterStatus)) {
                filtered.add(a);
            }
        }

        System.out.println("\nApplicants with status: " + filterStatus);
        if (filtered.isEmpty()) {
            System.out.println("[!] No applicants found with this status.");
        } else {
            printTableHeader();
            for (Applicant a : filtered) {
                a.displayRow();
            }
            printTableFooter();
            System.out.println("Total: " + filtered.size() + " applicant(s)");
        }
    }

    // ─── 6. DELETE APPLICANT ─────────────────────────────────
    static void deleteApplicant() {
        System.out.println("\n===== DELETE APPLICANT =====");

        if (applicants.isEmpty()) {
            System.out.println("[!] No applicants to delete.");
            return;
        }

        System.out.print("Enter Applicant ID to delete: ");
        int id = getIntInput();

        Applicant found = findById(id);
        if (found == null) {
            System.out.println("[!] Applicant with ID " + id + " not found.");
            return;
        }

        System.out.println("Are you sure you want to delete: " + found.getName() + "? (yes/no)");
        String confirm = sc.nextLine().trim().toLowerCase();

        if (confirm.equals("yes")) {
            applicants.remove(found);
            System.out.println("[✓] Applicant deleted successfully.");
        } else {
            System.out.println("[!] Deletion cancelled.");
        }
    }

    // ─── 7. SUMMARY REPORT ───────────────────────────────────
    static void viewSummary() {
        System.out.println("\n===== SUMMARY REPORT =====");

        if (applicants.isEmpty()) {
            System.out.println("[!] No applicants on record.");
            return;
        }

        int applied = 0, interviewed = 0, hired = 0, rejected = 0;

        for (Applicant a : applicants) {
            switch (a.getStatus()) {
                case "Applied":     applied++;     break;
                case "Interviewed": interviewed++; break;
                case "Hired":       hired++;       break;
                case "Rejected":    rejected++;    break;
            }
        }

        System.out.println("----------------------------------");
        System.out.printf("  %-15s : %d%n", "Applied",     applied);
        System.out.printf("  %-15s : %d%n", "Interviewed", interviewed);
        System.out.printf("  %-15s : %d%n", "Hired",       hired);
        System.out.printf("  %-15s : %d%n", "Rejected",    rejected);
        System.out.println("----------------------------------");
        System.out.printf("  %-15s : %d%n", "TOTAL",       applicants.size());
        System.out.println("----------------------------------");

        // Hire rate
        if ((hired + rejected) > 0) {
            double hireRate = (double) hired / (hired + rejected) * 100;
            System.out.printf("  Hire Rate       : %.1f%%%n", hireRate);
        }
    }

    // ─── HELPER METHODS ──────────────────────────────────────
    static Applicant findById(int id) {
        for (Applicant a : applicants) {
            if (a.getId() == id) return a;
        }
        return null;
    }

    static void printTableHeader() {
        System.out.println("--------------------------------------------------------------------------------------------------");
        System.out.printf("%-5s %-20s %-20s %-15s %-15s %-20s%n",
                "ID", "Name", "Position", "Date Applied", "Status", "Notes");
        System.out.println("--------------------------------------------------------------------------------------------------");
    }

    static void printTableFooter() {
        System.out.println("--------------------------------------------------------------------------------------------------");
    }

    static int getIntInput() {
        while (true) {
            try {
                int val = Integer.parseInt(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.print("[!] Invalid input. Enter a number: ");
            }
        }
    }
}