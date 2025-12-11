package PetAdoptionSystem;

/**
 * Shelter — represents a pet shelter with fixed-size array of pets.
 * Simple lecture-style class with array-based storage.
 */
public class Shelter {
    private int id;
    private String name;
    private String location;
    private String phone;
    private Pet[] pets = new Pet[200];
    private int petCount = 0;

    public Shelter(int id, String name, String location, String phone) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void addPet(Pet p) {
        if (petCount < pets.length) {
            pets[petCount++] = p;
        }
    }

    public Pet[] getPets() {
        Pet[] out = new Pet[petCount];
        for (int i = 0; i < petCount; i++) {
            out[i] = pets[i];
        }
        return out;
    }

    public String toCSV() {
        return id + "," + escape(name) + "," + escape(location) + "," + escape(phone);
    }

    public static Shelter fromCSV(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("CSV line cannot be null or empty");
        }
        String[] parts = line.split(",", -1);
        if (parts.length < 4) {
            throw new IllegalArgumentException("CSV line must have at least 4 fields");
        }
        try {
            int id = Integer.parseInt(parts[0].trim());
            String name = unescape(parts[1]);
            String location = unescape(parts[2]);
            String phone = unescape(parts[3]);
            return new Shelter(id, name, location, phone);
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
