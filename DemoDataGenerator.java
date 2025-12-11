package PetAdoptionSystem;

/**
 * One-time helper to generate demo CSV data for testing.
 * 
 * It will create/overwrite:
 * - users.csv
 * - adopters.csv
 * - shelters.csv
 * - pets.csv
 * - adoptions.csv (empty)
 *
 * Run with:
 *   java -cp bin PetAdoptionSystem.DemoDataGenerator
 */
public class DemoDataGenerator {

    public static void main(String[] args) {
        try {
            SystemManager manager = new SystemManager();

            // --- Users ---
            // 1,admin,admin,Admin
            // 2,alice,pass,Adopter
            manager.addUser(new User(1, "admin", "admin", "Admin"));
            manager.addUser(new User(2, "alice", "pass", "Adopter"));

            // --- Adopters ---
            // 1,Alice,0100000000,alice@example.com,Cairo
            manager.addAdopter(new Adopter(1, "Alice", "0100000000", "alice@example.com", "Cairo"));

            // --- Shelters ---
            // 10,Happy Paws Shelter,Nasr City,0123456789
            // 20,Safe Home Shelter,Heliopolis,0111111111
            manager.addShelter(new Shelter(10, "Happy Paws Shelter", "Nasr City", "0123456789"));
            manager.addShelter(new Shelter(20, "Safe Home Shelter", "Heliopolis", "0111111111"));

            // --- Pets ---
            // 1,Bella,Dog,Labrador,3,Healthy,false,10
            // 2,Misty,Cat,Persian,2,Healthy,false,10
            // 3,Rocky,Dog,German Shepherd,5,Injured,false,20
            // 4,Luna,Cat,Siamese,1,Healthy,true,20
            manager.addPet(new Pet(1, "Bella", "Dog", "Labrador", 3, "Healthy", false, 10));
            manager.addPet(new Pet(2, "Misty", "Cat", "Persian", 2, "Healthy", false, 10));
            manager.addPet(new Pet(3, "Rocky", "Dog", "German Shepherd", 5, "Injured", false, 20));
            manager.addPet(new Pet(4, "Luna", "Cat", "Siamese", 1, "Healthy", true, 20));

            // No initial adoptions (adoptions.csv will be empty)
            // Just let the array be empty.

            // Write everything to CSV files in the project root
            FileHandler.writeAll(manager);

            System.out.println("✅ Demo CSV files written successfully.");
            System.out.println("   You should now see users.csv, adopters.csv, shelters.csv, pets.csv, adoptions.csv");
        } catch (Exception e) {
            System.out.println("❌ Failed to generate demo data: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
