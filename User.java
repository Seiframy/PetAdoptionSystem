package PetAdoptionSystem;

public class User {
    private int id;
    private String username;
    private String password;
    private String role; // "ADMIN" or "ADOPTER"

    public User(int id, String username, String password, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String toCSV() {
        return id + "," + escape(username) + "," + escape(password) + "," + escape(role);
    }

    public static User fromCSV(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("CSV line cannot be null or empty");
        }
        String[] parts = line.split(",", -1);
        if (parts.length < 4) {
            throw new IllegalArgumentException("CSV line must have at least 4 fields");
        }
        try {
            int id = Integer.parseInt(parts[0].trim());
            String username = unescape(parts[1]);
            String password = unescape(parts[2]);
            String role = unescape(parts[3]);
            return new User(id, username, password, role);
        } catch (NumberFormatException nfe) {
            throw new IllegalArgumentException("Invalid id field: " + parts[0], nfe);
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
