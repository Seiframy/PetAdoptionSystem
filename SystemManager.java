package PetAdoptionSystem;

import javax.swing.JOptionPane;

public class SystemManager {
    private User[] users = new User[100];
    private int userCount = 0;

    private Pet[] pets = new Pet[200];
    private int petCount = 0;

    private Adopter[] adopters = new Adopter[200];
    private int adopterCount = 0;

    private Shelter[] shelters = new Shelter[100];
    private int shelterCount = 0;

    private Adoption[] adoptions = new Adoption[500];
    private int adoptionCount = 0;

    // When true, suppress GUI notifications (used while loading from files)
    private boolean suppressNotifications = false;

    public SystemManager() {
        // simple constructor
    }

    public void addUser(User user) {
        if (userCount < users.length) {
            users[userCount++] = user;
        }
    }

    public void addPet(Pet pet) {
        if (petCount < pets.length) {
            pets[petCount++] = pet;
        }
    }

    public void addAdopter(Adopter adopter) {
        if (adopterCount < adopters.length) {
            adopters[adopterCount++] = adopter;
        }
    }

    public void addShelter(Shelter shelter) {
        if (shelterCount < shelters.length) {
            shelters[shelterCount++] = shelter;
        }
    }

    public void addAdoption(Adoption adoption) {
        if (adoptionCount < adoptions.length) {
            adoptions[adoptionCount++] = adoption;

            // Send notification email to adopter (email sending may be stubbed)
            Adopter adopter = findAdopterById(adoption.getAdopterId());
            if (adopter != null) {
                String email = adopter.getEmail();
                String subject = "Adoption Request Received";
                String message = "Your adoption request has been submitted.";
                NotificationService.sendEmail(email, subject, message);

                // Show simple popup to user when not suppressed (e.g., not during file load)
                if (!suppressNotifications) {
                    JOptionPane.showMessageDialog(null, "Your adoption request has been submitted!");
                }
            }
        }
    }

    public boolean approveAdoption(int adoptionId, String newStatus) {
        return approveAdoption(adoptionId, newStatus, null);
    }

    public boolean approveAdoption(int adoptionId, String newStatus, Runnable refreshCallback) {
        if (newStatus == null) {
            return false;
        }

        try {
            updateAdoptionStatus(adoptionId, newStatus);
            if (refreshCallback != null) {
                refreshCallback.run();
            }
            return true;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error updating adoption: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    // Update adoption status with correct pet availability logic
    public void updateAdoptionStatus(int adoptionId, String newStatus) throws java.io.IOException {
        // Find adoption by ID
        Adoption adoption = null;
        for (int i = 0; i < adoptionCount; i++) {
            if (adoptions[i] != null && adoptions[i].getId() == adoptionId) {
                adoption = adoptions[i];
                break;
            }
        }

        if (adoption == null) {
            throw new IllegalArgumentException("Adoption not found with ID: " + adoptionId);
        }

        // Store old status
        String oldStatus = adoption.getStatus();

        // Update adoption status
        adoption.setStatus(newStatus);

        // Get the pet
        Pet pet = findPetById(adoption.getPetId());
        if (pet == null) {
            throw new IllegalArgumentException("Pet not found with ID: " + adoption.getPetId());
        }

        // Apply correct logic based on old status and new status
        if ("REQUESTED".equalsIgnoreCase(oldStatus)) {
            if ("APPROVED".equalsIgnoreCase(newStatus)) {
                pet.setAdopted(true);
            }
            // If rejected, do nothing (pet stays available)
        } else if ("APPROVED".equalsIgnoreCase(oldStatus)) {
            if ("REJECTED".equalsIgnoreCase(newStatus)) {
                pet.setAdopted(false);
            }
            // If still approved, do nothing
        } else if ("REJECTED".equalsIgnoreCase(oldStatus)) {
            if ("APPROVED".equalsIgnoreCase(newStatus)) {
                pet.setAdopted(true);
            }
            // If still rejected, do nothing (pet stays available)
        }

        // Persist changes to file
        FileHandler.writeAll(this);
    }

    // Allow callers (e.g., FileHandler) to suppress UI notifications temporarily
    public void setSuppressNotifications(boolean suppress) {
        this.suppressNotifications = suppress;
    }

    // Helper method to find adopter by ID
    private Adopter findAdopterById(int adopterId) {
        for (int i = 0; i < adopterCount; i++) {
            Adopter a = adopters[i];
            if (a != null && a.getId() == adopterId) {
                return a;
            }
        }
        return null;
    }

    // Helper method to find pet by ID
    private Pet findPetById(int petId) {
        for (int i = 0; i < petCount; i++) {
            Pet p = pets[i];
            if (p != null && p.getId() == petId) {
                return p;
            }
        }
        return null;
    }

    // Simple helper to copy arrays
    private static <T> T[] copyOf(T[] source, int count) {
        // Use java.util.Arrays.copyOf for correct runtime type
        return java.util.Arrays.copyOf(source, count);
    }

    // Simplified login: loop users and match credentials
    public User login(String username, String password) {
        for (int i = 0; i < userCount; i++) {
            User u = users[i];
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    public Pet[] searchPetsBySpecies(String species) {
        Pet[] result = new Pet[petCount];
        int count = 0;
        for (int i = 0; i < petCount; i++) {
            Pet p = pets[i];
            if (p.getSpecies().equalsIgnoreCase(species)) {
                result[count++] = p;
            }
        }
        return copyOf(result, count);
    }

    public Pet[] searchPetsByBreed(String breed) {
        Pet[] result = new Pet[petCount];
        int count = 0;
        for (int i = 0; i < petCount; i++) {
            Pet p = pets[i];
            if (p.getBreed().equalsIgnoreCase(breed)) {
                result[count++] = p;
            }
        }
        return copyOf(result, count);
    }

    public Pet[] getAvailablePets() {
        Pet[] result = new Pet[petCount];
        int count = 0;
        for (int i = 0; i < petCount; i++) {
            Pet p = pets[i];
            if (!p.isAdopted()) {
                result[count++] = p;
            }
        }
        return copyOf(result, count);
    }

    public Pet[] searchAvailablePetsBySpecies(String species) {
        Pet[] result = new Pet[petCount];
        int count = 0;
        for (int i = 0; i < petCount; i++) {
            Pet p = pets[i];
            if (p.getSpecies().equalsIgnoreCase(species) && !p.isAdopted()) {
                result[count++] = p;
            }
        }
        return copyOf(result, count);
    }

    public Pet[] searchPetsByAgeRange(int minAge, int maxAge) {
        Pet[] result = new Pet[petCount];
        int count = 0;
        for (int i = 0; i < petCount; i++) {
            Pet p = pets[i];
            if (p.getAge() >= minAge && p.getAge() <= maxAge) {
                result[count++] = p;
            }
        }
        return copyOf(result, count);
    }

    // Unified advanced search with multiple filters
    public Pet[] searchPets(String species, String breed, int minAge, int maxAge) {
        Pet[] result = new Pet[petCount];
        int count = 0;

        for (int i = 0; i < petCount; i++) {
            Pet p = pets[i];
            if (p == null)
                continue;

            // Check species filter (if not null/empty)
            if (species != null && !species.isEmpty()) {
                if (!p.getSpecies().equalsIgnoreCase(species)) {
                    continue;
                }
            }

            // Check breed filter (if not null/empty)
            if (breed != null && !breed.isEmpty()) {
                if (!p.getBreed().equalsIgnoreCase(breed)) {
                    continue;
                }
            }

            // Check minimum age filter (if not -1)
            if (minAge != -1) {
                if (p.getAge() < minAge) {
                    continue;
                }
            }

            // Check maximum age filter (if not -1)
            if (maxAge != -1) {
                if (p.getAge() > maxAge) {
                    continue;
                }
            }

            // All filters passed
            result[count++] = p;
        }

        return copyOf(result, count);
    }

    public User[] getUsers() {
        return copyOf(users, userCount);
    }

    public int getUserCount() {
        return userCount;
    }

    public Pet[] getPets() {
        return copyOf(pets, petCount);
    }

    public int getPetCount() {
        return petCount;
    }

    public Adopter[] getAdopters() {
        return copyOf(adopters, adopterCount);
    }

    public int getAdopterCount() {
        return adopterCount;
    }

    public Shelter[] getShelters() {
        return copyOf(shelters, shelterCount);
    }

    public int getShelterCount() {
        return shelterCount;
    }

    public Adoption[] getAdoptions() {
        return copyOf(adoptions, adoptionCount);
    }

    public int getAdoptionCount() {
        return adoptionCount;
    }
}
