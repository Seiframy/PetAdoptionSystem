package PetAdoptionSystem;

/**
 * Adopter entity for the Pet Adoption System.
 *
 * Fields (exact CSV order): id,name,phone,email,address
 * Required public methods:
 * - public String toCSV()
 * - public static Adopter fromCSV(String line)
 */
public class Adopter {
    private int id;
    private String name;
    private String phone;
    private String email;
    private String address;

    public Adopter(int id, String name, String phone, String email, String address) {
        setId(id);
        setName(name);
        setPhone(phone);
        setEmail(email);
        setAddress(address);
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0)
            throw new IllegalArgumentException("id must be non-negative");
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = (name == null) ? "" : name.trim();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = (phone == null) ? "" : phone.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = (email == null) ? "" : email.trim();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = (address == null) ? "" : address.trim();
    }

    @Override
    public String toString() {
        return "Adopter{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    // CSV helpers (exact order: id,name,phone,email,address)
    public String toCSV() {
        return id + "," + escape(name) + "," + escape(phone) + "," + escape(email) + "," + escape(address);
    }

    public static Adopter fromCSV(String line) {
        if (line == null)
            throw new IllegalArgumentException("line is null");
        String[] parts = line.split(",", -1);
        if (parts.length < 5) {
            throw new IllegalArgumentException("Invalid adopter CSV line (expected 5 fields): " + line);
        }
        int parsedId;
        try {
            parsedId = Integer.parseInt(parts[0].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid id in adopter CSV: " + parts[0]);
        }
        String name = unescape(parts[1]);
        String phone = unescape(parts[2]);
        String email = unescape(parts[3]);
        String address = unescape(parts[4]);
        return new Adopter(parsedId, name, phone, email, address);
    }

    // Minimal escaping for commas and backslashes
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
