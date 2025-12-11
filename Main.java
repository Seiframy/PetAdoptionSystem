package PetAdoptionSystem;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        SystemManager manager = new SystemManager();
        Scanner sc = new Scanner(System.in);

        // Load all data from CSV
        try {
            FileHandler.readAll(manager);
        } catch (Exception e) {
            System.out.println("Error while reading data: " + e.getMessage());
        }

        System.out.println("=====================================");
        System.out.println("       PET ADOPTION SYSTEM           ");
        System.out.println("=====================================");

        while (true) {

            System.out.println("\n1. Login");
            System.out.println("2. Exit");
            System.out.print("Choose: ");
            int choice = safeInt(sc);

            if (choice == 1) {

                System.out.print("Enter username: ");
                String user = sc.next();

                System.out.print("Enter password: ");
                String pass = sc.next();

                User logged = manager.login(user, pass);

                if (logged == null) {
                    System.out.println("Invalid login.");
                } else {
                    if (logged.getRole().equalsIgnoreCase("ADMIN")) {
                        adminMenu(manager, sc);
                    } else {
                        adopterMenu(manager, sc, logged);
                    }
                }

            } else if (choice == 2) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        // Saving changes
        try {
            FileHandler.writeAll(manager);
        } catch (Exception e) {
            System.out.println("Error saving data: " + e.getMessage());
        }

        System.out.println("System closed.");
        sc.close();
    }

    //=======================
    // ADMIN MENU
    //=======================
    private static void adminMenu(SystemManager manager, Scanner sc) {

        while (true) {

            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Pet");
            System.out.println("2. Add Adopter");
            System.out.println("3. List All Pets");
            System.out.println("4. List Available Pets");
            System.out.println("5. Search Pets");
            System.out.println("6. Approve/Reject Adoption");
            System.out.println("7. Back");
            System.out.print("Choose: ");
            int choice = safeInt(sc);

            if (choice == 1) {
                addPet(manager, sc);
            } else if (choice == 2) {
                addAdopter(manager, sc);
            } else if (choice == 3) {
                listPets(manager);
            } else if (choice == 4) {
                listAvailablePets(manager);
            } else if (choice == 5) {
                searchPets(manager, sc);
            } else if (choice == 6) {
                approveReject(manager, sc);
            } else if (choice == 7) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    //=======================
    // ADOPTER MENU
    //=======================
    private static void adopterMenu(SystemManager manager, Scanner sc, User logged) {

        while (true) {

            System.out.println("\n--- ADOPTER MENU ---");
            System.out.println("1. View All Pets");
            System.out.println("2. View Available Pets");
            System.out.println("3. Request Adoption");
            System.out.println("4. Back");
            System.out.print("Choose: ");
            int choice = safeInt(sc);

            if (choice == 1) {
                listPets(manager);
            } else if (choice == 2) {
                listAvailablePets(manager);
            } else if (choice == 3) {
                requestAdoption(manager, sc);
            } else if (choice == 4) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    //=======================
    // FUNCTIONS
    //=======================

    private static void addPet(SystemManager manager, Scanner sc) {

        System.out.print("Pet ID: ");
        int id = safeInt(sc);

        System.out.print("Name: ");
        String name = sc.next();

        System.out.print("Species: ");
        String species = sc.next();

        System.out.print("Breed: ");
        String breed = sc.next();

        System.out.print("Age: ");
        int age = safeInt(sc);

        System.out.print("Health Status: ");
        String health = sc.next();

        System.out.print("Shelter ID: ");
        int sid = safeInt(sc);

        Pet p = new Pet(id, name, species, breed, age, health, false, sid);
        manager.addPet(p);

        System.out.println("Pet added.");
    }

    private static void addAdopter(SystemManager manager, Scanner sc) {

        System.out.print("Adopter ID: ");
        int id = safeInt(sc);

        System.out.print("Name: ");
        String name = sc.next();

        System.out.print("Phone: ");
        String phone = sc.next();

        System.out.print("Email: ");
        String email = sc.next();

        System.out.print("Address: ");
        String address = sc.next();

        Adopter ad = new Adopter(id, name, phone, email, address);
        manager.addAdopter(ad);

        System.out.println("Adopter added.");
    }

    private static void listPets(SystemManager manager) {
        Pet[] ps = manager.getPets();
        System.out.println("\n--- ALL PETS ---");
        for (int i = 0; i < ps.length; i++) {
            System.out.println(ps[i]);
        }
    }

    private static void listAvailablePets(SystemManager manager) {
        Pet[] ps = manager.getAvailablePets();
        System.out.println("\n--- AVAILABLE PETS ---");
        for (int i = 0; i < ps.length; i++) {
            System.out.println(ps[i]);
        }
    }

    private static void searchPets(SystemManager manager, Scanner sc) {

        System.out.println("\nSearch by:");
        System.out.println("1. Species");
        System.out.println("2. Breed");
        System.out.println("3. Age Range");
        System.out.print("Choose: ");
        int ch = safeInt(sc);

        if (ch == 1) {
            System.out.print("Species: ");
            String species = sc.next();
            Pet[] r = manager.searchPetsBySpecies(species);
            printResults(r);
        } else if (ch == 2) {
            System.out.print("Breed: ");
            String breed = sc.next();
            Pet[] r = manager.searchPetsByBreed(breed);
            printResults(r);
        } else if (ch == 3) {
            System.out.print("Min age: ");
            int min = safeInt(sc);

            System.out.print("Max age: ");
            int max = safeInt(sc);

            Pet[] r = manager.searchPetsByAgeRange(min, max);
            printResults(r);
        }
    }

    private static void printResults(Pet[] r) {
        System.out.println("\n--- SEARCH RESULTS ---");
        for (int i = 0; i < r.length; i++) {
            System.out.println(r[i]);
        }
    }

    private static void approveReject(SystemManager manager, Scanner sc) {
        Adoption[] ads = manager.getAdoptions();

        System.out.println("\n--- ADOPTION REQUESTS ---");
        for (int i = 0; i < ads.length; i++) {
            System.out.println("ID: " + ads[i].getId() +
                    " Pet: " + ads[i].getPetId() +
                    " Adopter: " + ads[i].getAdopterId() +
                    " Status: " + ads[i].getStatus());
        }

        System.out.print("\nEnter Adoption ID to update: ");
        int id = safeInt(sc);

        System.out.print("New status (APPROVED/REJECTED): ");
        String st = sc.next();

        for (int i = 0; i < ads.length; i++) {
            if (ads[i].getId() == id) {
                ads[i].setStatus(st);
                System.out.println("Updated.");
                return;
            }
        }
        System.out.println("Not found.");
    }

    private static void requestAdoption(SystemManager manager, Scanner sc) {

        System.out.print("Adoption ID: ");
        int id = safeInt(sc);

        System.out.print("Pet ID: ");
        int pid = safeInt(sc);

        System.out.print("Adopter ID: ");
        int aid = safeInt(sc);

        System.out.print("Date: ");
        String date = sc.next();

        Adoption ad = new Adoption(id, pid, aid, date, "REQUESTED");
        manager.addAdoption(ad);

        System.out.println("Request submitted.");
    }

    private static int safeInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Enter a number:");
            sc.next();
        }
        return sc.nextInt();
    }
}
