package PetAdoptionSystem;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandler {

    private static final String BASE_DIR = "C:\\launch_output\\";
    private static final String USERS_FILE = BASE_DIR + "users.csv";
    private static final String PETS_FILE = BASE_DIR + "pets.csv";
    private static final String ADOPTERS_FILE = BASE_DIR + "adopters.csv";
    private static final String SHELTERS_FILE = BASE_DIR + "shelters.csv";
    private static final String ADOPTIONS_FILE = BASE_DIR + "adoptions.csv";

    public static void readAll(SystemManager manager) throws IOException {
        if (manager == null)
            throw new IllegalArgumentException("manager null");

        String[] shelterLines = readFile(SHELTERS_FILE);
        for (int i = 0; i < shelterLines.length; i++) {
            String line = shelterLines[i];
            Shelter s = Shelter.fromCSV(line);
            if (s != null) {
                manager.addShelter(s);
            }
        }

        String[] userLines = readFile(USERS_FILE);
        for (int i = 0; i < userLines.length; i++) {
            String line = userLines[i];
            User u = User.fromCSV(line);
            if (u != null) {
                manager.addUser(u);
            }
        }

        String[] adopterLines = readFile(ADOPTERS_FILE);
        for (int i = 0; i < adopterLines.length; i++) {
            String line = adopterLines[i];
            Adopter a = Adopter.fromCSV(line);
            if (a != null) {
                manager.addAdopter(a);
            }
        }

        String[] petLines = readFile(PETS_FILE);
        for (int i = 0; i < petLines.length; i++) {
            String line = petLines[i];
            Pet p = Pet.fromCSV(line);
            if (p != null) {
                manager.addPet(p);
            }
        }

        String[] adoptionLines = readFile(ADOPTIONS_FILE);
        // Suppress UI notifications while loading adoptions from files
        manager.setSuppressNotifications(true);
        for (int i = 0; i < adoptionLines.length; i++) {
            String line = adoptionLines[i];
            Adoption ad = Adoption.fromCSV(line);
            if (ad != null) {
                manager.addAdoption(ad);
            }
        }
        manager.setSuppressNotifications(false);

        Pet[] pets = manager.getPets();
        Shelter[] shelters = manager.getShelters();
        for (int i = 0; i < pets.length; i++) {
            Pet p = pets[i];
            if (p == null)
                continue;
            for (int j = 0; j < shelters.length; j++) {
                Shelter s = shelters[j];
                if (s == null)
                    continue;
                if (p.getShelterId() == s.getId()) {
                    s.addPet(p);
                }
            }
        }
    }

    public static void writeAll(SystemManager manager) throws IOException {
        if (manager == null)
            throw new IllegalArgumentException("manager null");

        // Ensure target directory exists
        File dir = new File(BASE_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // (pets are written later in the method to avoid duplication)

        User[] users = manager.getUsers();
        String[] userLines = new String[users.length];
        for (int i = 0; i < users.length; i++) {
            if (users[i] != null)
                userLines[i] = users[i].toCSV();
        }
        writeLines(USERS_FILE, userLines);

        Shelter[] sh = manager.getShelters();
        String[] shelterLines = new String[sh.length];
        for (int i = 0; i < sh.length; i++) {
            if (sh[i] != null)
                shelterLines[i] = sh[i].toCSV();
        }
        writeLines(SHELTERS_FILE, shelterLines);

        Adopter[] ads = manager.getAdopters();
        String[] adopterLines = new String[ads.length];
        for (int i = 0; i < ads.length; i++) {
            if (ads[i] != null)
                adopterLines[i] = ads[i].toCSV();
        }
        writeLines(ADOPTERS_FILE, adopterLines);

        Pet[] ps = manager.getPets();
        String[] petLines2 = new String[ps.length];
        for (int i = 0; i < ps.length; i++) {
            if (ps[i] != null)
                petLines2[i] = ps[i].toCSV();
        }
        writeLines(PETS_FILE, petLines2);

        Adoption[] apts = manager.getAdoptions();
        String[] adoptionLines = new String[apts.length];
        for (int i = 0; i < apts.length; i++) {
            if (apts[i] != null)
                adoptionLines[i] = apts[i].toCSV();
        }
        writeLines(ADOPTIONS_FILE, adoptionLines);
    }

    private static String[] readFile(String filename) throws IOException {
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            while ((br.readLine()) != null) {
                count++;
            }
        } catch (IOException e) {
            return new String[0];
        }

        String[] lines = new String[count];
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            int index = 0;
            while ((line = br.readLine()) != null) {
                lines[index++] = line;
            }
        } catch (IOException e) {
            return new String[0];
        }

        return lines;
    }

    private static void writeLines(String filename, String[] lines) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (int i = 0; i < lines.length; i++) {
                if (lines[i] != null) {
                    bw.write(lines[i]);
                    bw.newLine();
                }
            }
        }
    }
}