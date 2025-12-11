package PetAdoptionSystem;

public class Adoption {
    private int id;
    private int petId;
    private int adopterId;
    private String date; // For simplicity; you can later use LocalDate
    private String status; // REQUESTED / APPROVED / REJECTED / CANCELLED

    public Adoption(int id, int petId, int adopterId, String date, String status) {
        this.id = id;
        this.petId = petId;
        this.adopterId = adopterId;
        this.date = date;
        this.status = status;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPetId() {
        return petId;
    }

    public void setPetId(int petId) {
        this.petId = petId;
    }

    public int getAdopterId() {
        return adopterId;
    }

    public void setAdopterId(int adopterId) {
        this.adopterId = adopterId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String toCSV() {
        return id + "," + petId + "," + adopterId + "," + escape(date) + "," + escape(status);
    }

    public static Adoption fromCSV(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null; // ignore empty lines safely
        }
        String[] parts = line.split(",", -1);
        if (parts.length < 5) {
            throw new IllegalArgumentException("CSV line must have at least 5 fields");
        }
        try {
            int id = Integer.parseInt(parts[0].trim());
            int petId = Integer.parseInt(parts[1].trim());
            int adopterId = Integer.parseInt(parts[2].trim());
            String date = unescape(parts[3]);
            String status = unescape(parts[4]);
            return new Adoption(id, petId, adopterId, date, status);
        } catch (NumberFormatException nfe) {
            throw new IllegalArgumentException("Invalid numeric field in CSV", nfe);
        }
    }

    private static String escape(String s) {
        if (s == null)
            return "";
        return s.replace("\\", "\\\\").replace(",", "\\,");
    }

    private static String unescape(String s) {
        if (s == null)
            return "";
        return s.replace("\\,", ",").replace("\\\\", "\\");
    }
}
