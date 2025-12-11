package PetAdoptionSystem;

public class Pet {
    private int id;
    private String name;
    private String species;
    private String breed;
    private int age;
    private String healthStatus;
    private boolean adopted;
    private int shelterId;

    public Pet(int id, String name, String species, String breed,
            int age, String healthStatus, boolean adopted, int shelterId) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.breed = breed;
        this.age = age;
        this.healthStatus = healthStatus;
        this.adopted = adopted;
        this.shelterId = shelterId;
    }

    // Getters and setters
    // ... (same pattern)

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

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getHealthStatus() {
        return healthStatus;
    }

    public void setHealthStatus(String healthStatus) {
        this.healthStatus = healthStatus;
    }

    public boolean isAdopted() {
        return adopted;
    }

    public void setAdopted(boolean adopted) {
        this.adopted = adopted;
    }

    public int getShelterId() {
        return shelterId;
    }

    public void setShelterId(int shelterId) {
        this.shelterId = shelterId;
    }

    public String toCSV() {
        return id + "," + escape(name) + "," + escape(species) + "," + escape(breed) + "," + age + ","
                + escape(healthStatus) + "," + adopted + "," + shelterId;
    }

    public static Pet fromCSV(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("CSV line cannot be null or empty");
        }
        String[] parts = line.split(",", -1);
        if (parts.length < 8) {
            throw new IllegalArgumentException("CSV line must have at least 8 fields");
        }
        try {
            int id = Integer.parseInt(parts[0].trim());
            String name = unescape(parts[1]);
            String species = unescape(parts[2]);
            String breed = unescape(parts[3]);
            int age = Integer.parseInt(parts[4].trim());
            String health = unescape(parts[5]);
            boolean adopted = Boolean.parseBoolean(parts[6].trim());
            int shelterId = Integer.parseInt(parts[7].trim());
            return new Pet(id, name, species, breed, age, health, adopted, shelterId);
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

    @Override
    public String toString() {
        return "Pet{id=" + id + ", name='" + name + "', species='" + species + "', adopted=" + adopted + "}";
    }
}
