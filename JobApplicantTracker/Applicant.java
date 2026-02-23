public class Applicant {
    private int id;
    private String name;
    private String position;
    private String dateApplied;
    private String status;
    private String notes;

    // Constructor
    public Applicant(int id, String name, String position, String dateApplied) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.dateApplied = dateApplied;
        this.status = "Applied"; // default status
        this.notes = "N/A";
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPosition() { return position; }
    public String getDateApplied() { return dateApplied; }
    public String getStatus() { return status; }
    public String getNotes() { return notes; }

    // Setters
    public void setStatus(String status) { this.status = status; }
    public void setNotes(String notes) { this.notes = notes; }

    // Display row
    public void displayRow() {
        System.out.printf("%-5d %-20s %-20s %-15s %-15s %-20s%n",
                id, name, position, dateApplied, status, notes);
    }
}