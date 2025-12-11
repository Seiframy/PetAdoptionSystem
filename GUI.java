package PetAdoptionSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;

/**
 * Pet Adoption System GUI - Complete GUI with enhanced visuals.
 * Color palette, consistent fonts, sidebar navigation, header/footer templates.
 */
public class GUI {
    private static SystemManager manager;

    public static void main(String[] args) {
        try {
            manager = new SystemManager();
            FileHandler.readAll(manager);
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
            manager = new SystemManager();
        }

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                MainMenu mainMenu = new MainMenu(manager);
                mainMenu.setVisible(true);
            }
        });
    }
}

// Color palette constants
class ColorPalette {
    public static final Color HEADER_COLOR = new Color(224, 240, 255);
    public static final Color SIDEBAR_COLOR = new Color(245, 245, 245);
    public static final Color CONTENT_COLOR = Color.WHITE;
    public static final Color FOOTER_COLOR = new Color(238, 238, 238);
}

// Font constants
class FontPalette {
    public static final Font TITLE_FONT = new Font("Arial", Font.BOLD, 24);
    public static final Font HEADER_FONT = new Font("Arial", Font.BOLD, 18);
    public static final Font BODY_FONT = new Font("Arial", Font.PLAIN, 14);
    public static final Font SMALL_FONT = new Font("Arial", Font.PLAIN, 10);
}

/**
 * Main Menu - Entry point with four navigation buttons.
 */
class MainMenu extends JFrame {
    public MainMenu(SystemManager manager) {
        setTitle("Pet Adoption System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(0, 0));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ColorPalette.HEADER_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel titleLabel = new JLabel("Pet Adoption System");
        titleLabel.setFont(FontPalette.TITLE_FONT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Content
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new GridLayout(4, 1, 15, 15));
        contentPanel.setBackground(ColorPalette.CONTENT_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));

        JButton loginAdminBtn = createButton("Login as Admin");
        loginAdminBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new LoginWindow(manager, "Admin").setVisible(true);
            }
        });

        JButton loginAdopterBtn = createButton("Login as Adopter");
        loginAdopterBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new LoginWindow(manager, "Adopter").setVisible(true);
            }
        });

        JButton searchPetsBtn = createButton("Search Pets");
        searchPetsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new SearchPetsWindow(manager).setVisible(true);
            }
        });

        JButton analyticsBtn = createButton("Analytics");
        analyticsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new AnalyticsWindow(manager).setVisible(true);
            }
        });

        contentPanel.add(loginAdminBtn);
        contentPanel.add(loginAdopterBtn);
        contentPanel.add(searchPetsBtn);
        contentPanel.add(analyticsBtn);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(ColorPalette.FOOTER_COLOR);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        JLabel footerLabel = new JLabel("© 2025 Pet Adoption System. All rights reserved.");
        footerLabel.setFont(FontPalette.SMALL_FONT);
        footerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        footerPanel.add(footerLabel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FontPalette.BODY_FONT);
        btn.setPreferredSize(new Dimension(160, 40));
        btn.setFocusPainted(false);
        return btn;
    }
}

/**
 * Login Window - Admin/Adopter login form.
 */
class LoginWindow extends JFrame {
    public LoginWindow(SystemManager manager, String role) {
        setTitle("Login as " + role);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ColorPalette.HEADER_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel titleLabel = new JLabel("Login as " + role);
        titleLabel.setFont(FontPalette.HEADER_FONT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Form
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 15, 20));
        formPanel.setBackground(ColorPalette.CONTENT_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(FontPalette.BODY_FONT);
        JTextField userField = new JTextField();
        userField.setFont(FontPalette.BODY_FONT);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(FontPalette.BODY_FONT);
        JPasswordField passField = new JPasswordField();
        passField.setFont(FontPalette.BODY_FONT);

        formPanel.add(userLabel);
        formPanel.add(userField);
        formPanel.add(passLabel);
        formPanel.add(passField);
        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        btnPanel.setBackground(ColorPalette.FOOTER_COLOR);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JButton loginBtn = createButton("Login");
        loginBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                String username = userField.getText();
                String password = new String(passField.getPassword());
                User user = manager.login(username, password);
                if (user != null && user.getRole().equals(role)) {
                    JOptionPane.showMessageDialog(LoginWindow.this, "Login successful!");
                    dispose();
                    if (role.equals("Admin")) {
                        new AdminDashboard(manager, user).setVisible(true);
                    } else {
                        new AdopterDashboard(manager, user).setVisible(true);
                    }
                } else {
                    JOptionPane.showMessageDialog(LoginWindow.this, "Login failed!", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JButton cancelBtn = createButton("Cancel");
        cancelBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                dispose();
            }
        });

        btnPanel.add(loginBtn);
        btnPanel.add(cancelBtn);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FontPalette.BODY_FONT);
        btn.setPreferredSize(new Dimension(160, 40));
        btn.setFocusPainted(false);
        return btn;
    }
}

/**
 * Admin Dashboard - Admin interface with sidebar navigation and clickable stat
 * cards.
 */
class AdminDashboard extends JFrame {
    private SystemManager manager;

    public AdminDashboard(SystemManager manager, User user) {
        this.manager = manager;

        setTitle("Admin Dashboard");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ColorPalette.HEADER_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel titleLabel = new JLabel("Admin Dashboard - " + user.getUsername());
        titleLabel.setFont(FontPalette.HEADER_FONT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Sidebar
        JPanel sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setBackground(ColorPalette.SIDEBAR_COLOR);
        sidebarPanel.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));
        sidebarPanel.setPreferredSize(new Dimension(180, 0));

        JButton manageBtn = createSidebarButton("Manage Adoptions");
        manageBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new ManageAdoptionsWindow(manager, AdminDashboard.this).setVisible(true);
            }
        });

        JButton searchBtn = createSidebarButton("Advanced Search");
        searchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new SearchPetsWindow(manager).setVisible(true);
            }
        });

        JButton analyticsBtn = createSidebarButton("Analytics");
        analyticsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new AnalyticsWindow(manager).setVisible(true);
            }
        });

        JButton saveBtn = createSidebarButton("Save Data");
        saveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                try {
                    FileHandler.writeAll(manager);
                    JOptionPane.showMessageDialog(AdminDashboard.this, "Data saved!");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(AdminDashboard.this, "Save failed: " + ex.getMessage(), "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JButton logoutBtn = createSidebarButton("Logout");
        logoutBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                dispose();
            }
        });

        sidebarPanel.add(manageBtn);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(searchBtn);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(analyticsBtn);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(saveBtn);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(logoutBtn);
        sidebarPanel.add(Box.createVerticalGlue());

        // Content
        JPanel contentPanel = new JPanel(new BorderLayout(0, 0));
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(2, 3, 20, 20));
        centerPanel.setBackground(ColorPalette.CONTENT_COLOR);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Card 1: Total Users
        centerPanel.add(createStatCard("Total Users", manager.getUsers().length, new Runnable() {
            public void run() {
                showUsersTable();
            }
        }));

        // Card 2: Total Pets
        centerPanel.add(createStatCard("Total Pets", manager.getPets().length, new Runnable() {
            public void run() {
                showPetsTable();
            }
        }));

        // Card 3: Total Adopters
        centerPanel.add(createStatCard("Total Adopters", manager.getAdopters().length, new Runnable() {
            public void run() {
                showAdoptersTable();
            }
        }));

        // Card 4: Total Shelters
        centerPanel.add(createStatCard("Total Shelters", manager.getShelters().length, new Runnable() {
            public void run() {
                showSheltersTable();
            }
        }));

        // Card 5: Total Adoptions
        centerPanel.add(createStatCard("Total Adoptions", manager.getAdoptionCount(), new Runnable() {
            public void run() {
                showAdoptionsTable();
            }
        }));

        // Card 6: Available Pets
        centerPanel.add(createStatCard("Available Pets", manager.getAvailablePets().length, new Runnable() {
            public void run() {
                showAvailablePetsTable();
            }
        }));

        contentPanel.add(sidebarPanel, BorderLayout.WEST);
        contentPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(ColorPalette.FOOTER_COLOR);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        JLabel footerLabel = new JLabel("© 2025 Pet Adoption System. All rights reserved.");
        footerLabel.setFont(FontPalette.SMALL_FONT);
        footerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        footerPanel.add(footerLabel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    @Override
    public void setVisible(boolean visible) {
        if (visible) {
            revalidate();
            repaint();
        }
        super.setVisible(visible);
    }

    public void refreshDashboardCounts() {
        revalidate();
        repaint();
    }

    // Helper method to create a clickable stat card
    private JPanel createStatCard(String title, int value, Runnable onClick) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(new Color(240, 248, 255));
        card.setBorder(BorderFactory.createLineBorder(new Color(200, 220, 240), 2));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FontPalette.HEADER_FONT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setForeground(new Color(50, 50, 50));

        JLabel valueLabel = new JLabel("" + value);
        valueLabel.setFont(FontPalette.TITLE_FONT);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        valueLabel.setForeground(new Color(0, 102, 204));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        // Mouse listener for clicking
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                onClick.run();
            }

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                card.setBackground(new Color(220, 240, 255));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                card.setBackground(new Color(240, 248, 255));
            }
        });

        return card;
    }

    // Show Users table
    private void showUsersTable() {
        User[] users = manager.getUsers();
        String[] columns = { "ID", "Username", "Role" };
        Object[][] rows = new Object[users.length][3];

        for (int i = 0; i < users.length; i++) {
            if (users[i] != null) {
                rows[i][0] = users[i].getId();
                rows[i][1] = users[i].getUsername();
                rows[i][2] = users[i].getRole();
            }
        }

        showDetailTable("Total Users", columns, rows);
    }

    // Show Pets table
    private void showPetsTable() {
        Pet[] pets = manager.getPets();
        String[] columns = { "ID", "Name", "Species", "Age", "Health", "Adopted", "ShelterId" };
        Object[][] rows = new Object[pets.length][7];

        for (int i = 0; i < pets.length; i++) {
            if (pets[i] != null) {
                rows[i][0] = pets[i].getId();
                rows[i][1] = pets[i].getName();
                rows[i][2] = pets[i].getSpecies();
                rows[i][3] = pets[i].getAge();
                rows[i][4] = pets[i].getHealthStatus();
                rows[i][5] = pets[i].isAdopted();
                rows[i][6] = pets[i].getShelterId();
            }
        }

        showDetailTable("Total Pets", columns, rows);
    }

    // Show Adopters table
    private void showAdoptersTable() {
        Adopter[] adopters = manager.getAdopters();
        String[] columns = { "ID", "Name", "Phone", "Email" };
        Object[][] rows = new Object[adopters.length][4];

        for (int i = 0; i < adopters.length; i++) {
            if (adopters[i] != null) {
                rows[i][0] = adopters[i].getId();
                rows[i][1] = adopters[i].getName();
                rows[i][2] = adopters[i].getPhone();
                rows[i][3] = adopters[i].getEmail();
            }
        }

        showDetailTable("Total Adopters", columns, rows);
    }

    // Show Shelters table
    private void showSheltersTable() {
        Shelter[] shelters = manager.getShelters();
        String[] columns = { "ID", "Name", "Location", "Phone" };
        Object[][] rows = new Object[shelters.length][4];

        for (int i = 0; i < shelters.length; i++) {
            if (shelters[i] != null) {
                rows[i][0] = shelters[i].getId();
                rows[i][1] = shelters[i].getName();
                rows[i][2] = shelters[i].getLocation();
                rows[i][3] = shelters[i].getPhone();
            }
        }

        showDetailTable("Total Shelters", columns, rows);
    }

    // Show Adoptions table
    private void showAdoptionsTable() {
        Adoption[] adoptions = manager.getAdoptions();
        String[] columns = { "ID", "PetId", "AdopterId", "Date", "Status" };
        Object[][] rows = new Object[adoptions.length][5];

        for (int i = 0; i < adoptions.length; i++) {
            if (adoptions[i] != null) {
                rows[i][0] = adoptions[i].getId();
                rows[i][1] = adoptions[i].getPetId();
                rows[i][2] = adoptions[i].getAdopterId();
                rows[i][3] = adoptions[i].getDate();
                rows[i][4] = adoptions[i].getStatus();
            }
        }

        showDetailTable("Total Adoptions", columns, rows);
    }

    // Show Available Pets table
    private void showAvailablePetsTable() {
        Pet[] availablePets = manager.getAvailablePets();
        String[] columns = { "ID", "Name", "Species", "Age", "Health", "Adopted", "ShelterId" };
        Object[][] rows = new Object[availablePets.length][7];

        for (int i = 0; i < availablePets.length; i++) {
            if (availablePets[i] != null) {
                rows[i][0] = availablePets[i].getId();
                rows[i][1] = availablePets[i].getName();
                rows[i][2] = availablePets[i].getSpecies();
                rows[i][3] = availablePets[i].getAge();
                rows[i][4] = availablePets[i].getHealthStatus();
                rows[i][5] = availablePets[i].isAdopted();
                rows[i][6] = availablePets[i].getShelterId();
            }
        }

        showDetailTable("Available Pets", columns, rows);
    }

    // Generic method to show detail table in a new JFrame
    private void showDetailTable(String title, String[] columns, Object[][] rows) {
        JFrame detailFrame = new JFrame(title);
        detailFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        detailFrame.setSize(900, 500);
        detailFrame.setLocationRelativeTo(null);
        detailFrame.setResizable(true);

        DefaultTableModel tableModel = new DefaultTableModel(rows, columns);
        JTable table = new JTable(tableModel);
        table.setFont(FontPalette.BODY_FONT);
        table.setRowHeight(25);
        table.setEnabled(false);

        JScrollPane scrollPane = new JScrollPane(table);
        detailFrame.add(scrollPane, BorderLayout.CENTER);

        detailFrame.setVisible(true);
    }

    private JButton createSidebarButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FontPalette.BODY_FONT);
        btn.setPreferredSize(new Dimension(150, 40));
        btn.setMaximumSize(new Dimension(150, 40));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFocusPainted(false);
        return btn;
    }
}

/**
 * Adopter Dashboard - Adopter interface.
 */
class AdopterDashboard extends JFrame {
    private SystemManager manager;
    private User currentUser;
    private JLabel yourAdoptionsLabel;
    private JLabel availablePetsLabel;
    private DefaultListModel<String> listModel;

    public AdopterDashboard(SystemManager manager, User user) {
        this.manager = manager;
        this.currentUser = user;

        setTitle("Adopter Dashboard - " + user.getUsername());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(700, 550);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ColorPalette.HEADER_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel titleLabel = new JLabel("Adopter Dashboard - " + user.getUsername());
        titleLabel.setFont(FontPalette.HEADER_FONT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Content
        JPanel contentPanel = new JPanel(new BorderLayout(20, 20));
        contentPanel.setBackground(ColorPalette.CONTENT_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel infoPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        infoPanel.setBackground(ColorPalette.CONTENT_COLOR);
        yourAdoptionsLabel = new JLabel("Your Adoptions: 0");
        yourAdoptionsLabel.setFont(FontPalette.BODY_FONT);
        infoPanel.add(yourAdoptionsLabel);

        availablePetsLabel = new JLabel("Available Pets: 0");
        availablePetsLabel.setFont(FontPalette.BODY_FONT);
        infoPanel.add(availablePetsLabel);
        contentPanel.add(infoPanel, BorderLayout.NORTH);

        listModel = new DefaultListModel<String>();
        JList<String> requestsList = new JList<String>(listModel);
        requestsList.setFont(FontPalette.BODY_FONT);
        JScrollPane scrollPane = new JScrollPane(requestsList);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        refreshRequestsList();

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        btnPanel.setBackground(ColorPalette.FOOTER_COLOR);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(15, 50, 15, 50));

        JButton searchBtn = createButton("Search Pets");
        searchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new SearchPetsWindow(manager, user).setVisible(true);
                refreshRequestsList();
            }
        });

        JButton requestsBtn = createButton("My Requests");
        requestsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                new MyRequestsWindow(manager, user).setVisible(true);
            }
        });

        JButton logoutBtn = createButton("Logout");
        logoutBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                dispose();
            }
        });

        btnPanel.add(searchBtn);
        btnPanel.add(requestsBtn);
        btnPanel.add(logoutBtn);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    @Override
    public void setVisible(boolean visible) {
        if (visible) {
            refreshCounts();
            refreshRequestsList();
        }
        super.setVisible(visible);
    }

    private void refreshCounts() {
        // Count adoptions for current user
        int userAdoptions = 0;
        Adoption[] adoptions = manager.getAdoptions();
        for (int i = 0; i < adoptions.length; i++) {
            Adoption adoption = adoptions[i];
            if (adoption != null && adoption.getAdopterId() == currentUser.getId()) {
                userAdoptions++;
            }
        }
        yourAdoptionsLabel.setText("Your Adoptions: " + userAdoptions);

        // Count available pets
        int availablePets = 0;
        Pet[] allPets = manager.getAvailablePets();
        availablePets = allPets.length;
        availablePetsLabel.setText("Available Pets: " + availablePets);
    }

    private void refreshRequestsList() {
        listModel.clear();
        Adoption[] adoptions = manager.getAdoptions();
        int count = 0;

        for (int i = 0; i < adoptions.length; i++) {
            Adoption adoption = adoptions[i];
            if (adoption != null && adoption.getAdopterId() == currentUser.getId()) {
                Pet pet = findPetById(adoption.getPetId());
                String displayText;
                if (pet != null) {
                    displayText = pet.getName() + " — " + adoption.getStatus();
                } else {
                    displayText = "Pet " + adoption.getPetId() + " - Status: " + adoption.getStatus();
                }
                listModel.addElement(displayText);
                count++;
            }
        }

        if (count == 0) {
            listModel.addElement("No active requests");
        }
    }

    private Pet findPetById(int petId) {
        Pet[] pets = manager.getPets();
        for (int i = 0; i < pets.length; i++) {
            Pet p = pets[i];
            if (p != null && p.getId() == petId) {
                return p;
            }
        }
        return null;
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FontPalette.BODY_FONT);
        btn.setPreferredSize(new Dimension(160, 40));
        btn.setFocusPainted(false);
        return btn;
    }
}

/**
 * Search Pets Window - Pet search with filters.
 */
class SearchPetsWindow extends JFrame {
    private SystemManager manager;
    private User currentUser;
    private JTextField speciesField;
    private JTextField breedField;
    private JTextField minAgeField;
    private JTextField maxAgeField;
    private DefaultTableModel tableModel;
    private JTable resultsTable;

    // Constructor for admin/public search (no user)
    public SearchPetsWindow(SystemManager manager) {
        this(manager, null);
    }

    // Constructor for adopter search (with user)
    public SearchPetsWindow(SystemManager manager, User user) {
        this.manager = manager;
        this.currentUser = user;

        setTitle("Search Pets");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(950, 650);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ColorPalette.HEADER_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel titleLabel = new JLabel("Search Pets");
        titleLabel.setFont(FontPalette.HEADER_FONT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Filter panel
        JPanel filterPanel = new JPanel(new GridLayout(2, 4, 15, 15));
        filterPanel.setBackground(ColorPalette.CONTENT_COLOR);
        filterPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel speciesLabel = new JLabel("Species:");
        speciesLabel.setFont(FontPalette.BODY_FONT);
        speciesField = new JTextField();
        speciesField.setFont(FontPalette.BODY_FONT);

        JLabel breedLabel = new JLabel("Breed:");
        breedLabel.setFont(FontPalette.BODY_FONT);
        breedField = new JTextField();
        breedField.setFont(FontPalette.BODY_FONT);

        JLabel minAgeLabel = new JLabel("Min Age:");
        minAgeLabel.setFont(FontPalette.BODY_FONT);
        minAgeField = new JTextField();
        minAgeField.setFont(FontPalette.BODY_FONT);

        JLabel maxAgeLabel = new JLabel("Max Age:");
        maxAgeLabel.setFont(FontPalette.BODY_FONT);
        maxAgeField = new JTextField();
        maxAgeField.setFont(FontPalette.BODY_FONT);

        filterPanel.add(speciesLabel);
        filterPanel.add(speciesField);
        filterPanel.add(breedLabel);
        filterPanel.add(breedField);
        filterPanel.add(minAgeLabel);
        filterPanel.add(minAgeField);
        filterPanel.add(maxAgeLabel);
        filterPanel.add(maxAgeField);
        mainPanel.add(filterPanel, BorderLayout.NORTH);

        // Results table
        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(
                new String[] { "ID", "Name", "Species", "Breed", "Age", "Health", "Adopted", "Shelter" });
        resultsTable = new JTable(tableModel);
        resultsTable.setFont(FontPalette.BODY_FONT);
        resultsTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(resultsTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        btnPanel.setBackground(ColorPalette.FOOTER_COLOR);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(15, 200, 15, 200));

        JButton searchBtn = createButton("Search");
        searchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                refreshTable();
            }
        });

        JButton requestBtn = createButton("Request Adoption");
        requestBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                // Check if a user is logged in
                if (currentUser == null) {
                    JOptionPane.showMessageDialog(SearchPetsWindow.this, "Only adopters can request adoptions.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Check if exactly one row is selected
                int selectedRow = resultsTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(SearchPetsWindow.this, "Please select a pet to request adoption.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Read pet ID and name from selected row
                int petId = (int) tableModel.getValueAt(selectedRow, 0);
                String petName = (String) tableModel.getValueAt(selectedRow, 1);
                boolean adopted = Boolean.parseBoolean(tableModel.getValueAt(selectedRow, 6).toString());
                int adopterId = currentUser.getId();

                // Check if pet is already adopted
                if (adopted) {
                    JOptionPane.showMessageDialog(SearchPetsWindow.this,
                            "You cannot adopt this pet because it is already adopted.",
                            "Adoption Not Allowed",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Confirm adoption request
                int confirm = JOptionPane.showConfirmDialog(SearchPetsWindow.this,
                        "Request adoption for " + petName + "?", "Confirm", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        // Create new adoption
                        int newId = manager.getAdoptionCount() + 1;
                        Adoption adoption = new Adoption(newId, petId, adopterId,
                                java.time.LocalDate.now().toString(), "REQUESTED");

                        // Add adoption to manager
                        manager.addAdoption(adoption);

                        // Save to CSV
                        FileHandler.writeAll(manager);

                        // Refresh search results to update adopted flag
                        refreshTable();

                        // Success message (notification already shown by SystemManager)
                        JOptionPane.showMessageDialog(SearchPetsWindow.this, "Adoption request submitted!",
                                "Success", JOptionPane.INFORMATION_MESSAGE);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(SearchPetsWindow.this,
                                "Error submitting adoption request: " + ex.getMessage(), "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        JButton closeBtn = createButton("Close");
        closeBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                dispose();
            }
        });

        btnPanel.add(searchBtn);
        btnPanel.add(requestBtn);
        btnPanel.add(closeBtn);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FontPalette.BODY_FONT);
        btn.setPreferredSize(new Dimension(160, 40));
        btn.setFocusPainted(false);
        return btn;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);

        String speciesInput = speciesField.getText().trim();
        String breedInput = breedField.getText().trim();
        String minAgeInput = minAgeField.getText().trim();
        String maxAgeInput = maxAgeField.getText().trim();

        String species = speciesInput.isEmpty() ? null : speciesInput;
        String breed = breedInput.isEmpty() ? null : breedInput;

        int minAge = -1;
        int maxAge = -1;

        try {
            if (!minAgeInput.isEmpty()) {
                minAge = Integer.parseInt(minAgeInput);
            }
            if (!maxAgeInput.isEmpty()) {
                maxAge = Integer.parseInt(maxAgeInput);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(SearchPetsWindow.this, "Invalid age values!", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Pet[] results = manager.searchPets(species, breed, minAge, maxAge);

        for (int i = 0; i < results.length; i++) {
            Pet p = results[i];
            if (p != null) {
                tableModel.addRow(new Object[] { p.getId(), p.getName(), p.getSpecies(), p.getBreed(), p.getAge(),
                        p.getHealthStatus(), p.isAdopted(), p.getShelterId() });
            }
        }
    }
}

/**
 * Analytics Window - System statistics with clickable stat cards.
 */
class AnalyticsWindow extends JFrame {
    private SystemManager manager;

    public AnalyticsWindow(SystemManager manager) {
        this.manager = manager;
        setTitle("Analytics");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ColorPalette.HEADER_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel titleLabel = new JLabel("Analytics Dashboard");
        titleLabel.setFont(FontPalette.HEADER_FONT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Content with 6 stat cards (2x3 grid)
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(2, 3, 20, 20));
        centerPanel.setBackground(ColorPalette.CONTENT_COLOR);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Card 1: Total Users
        centerPanel.add(createStatCard("Total Users", manager.getUsers().length, new Runnable() {
            public void run() {
                showUsersTable();
            }
        }));

        // Card 2: Total Pets
        centerPanel.add(createStatCard("Total Pets", manager.getPets().length, new Runnable() {
            public void run() {
                showPetsTable();
            }
        }));

        // Card 3: Total Adopters
        centerPanel.add(createStatCard("Total Adopters", manager.getAdopters().length, new Runnable() {
            public void run() {
                showAdoptersTable();
            }
        }));

        // Card 4: Total Shelters
        centerPanel.add(createStatCard("Total Shelters", manager.getShelters().length, new Runnable() {
            public void run() {
                showSheltersTable();
            }
        }));

        // Card 5: Total Adoptions
        centerPanel.add(createStatCard("Total Adoptions", manager.getAdoptionCount(), new Runnable() {
            public void run() {
                showAdoptionsTable();
            }
        }));

        // Card 6: Available Pets
        centerPanel.add(createStatCard("Available Pets", manager.getAvailablePets().length, new Runnable() {
            public void run() {
                showAvailablePetsTable();
            }
        }));

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(ColorPalette.FOOTER_COLOR);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        JLabel footerLabel = new JLabel("© 2025 Pet Adoption System. All rights reserved.");
        footerLabel.setFont(FontPalette.SMALL_FONT);
        footerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        footerPanel.add(footerLabel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    @Override
    public void setVisible(boolean visible) {
        if (visible) {
            // Refresh the window content
            revalidate();
            repaint();
        }
        super.setVisible(visible);
    }

    // Helper method to create a clickable stat card
    private JPanel createStatCard(String title, int value, Runnable onClick) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(new Color(240, 248, 255));
        card.setBorder(BorderFactory.createLineBorder(new Color(200, 220, 240), 2));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FontPalette.HEADER_FONT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setForeground(new Color(50, 50, 50));

        JLabel valueLabel = new JLabel("" + value);
        valueLabel.setFont(FontPalette.TITLE_FONT);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        valueLabel.setForeground(new Color(0, 102, 204));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        // Mouse listener for clicking
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                onClick.run();
            }

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                card.setBackground(new Color(220, 240, 255));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                card.setBackground(new Color(240, 248, 255));
            }
        });

        return card;
    }

    // Show Users table
    private void showUsersTable() {
        User[] users = manager.getUsers();
        String[] columns = { "ID", "Username", "Role" };
        Object[][] rows = new Object[users.length][3];

        for (int i = 0; i < users.length; i++) {
            if (users[i] != null) {
                rows[i][0] = users[i].getId();
                rows[i][1] = users[i].getUsername();
                rows[i][2] = users[i].getRole();
            }
        }

        showDetailTable("Total Users", columns, rows);
    }

    // Show Pets table
    private void showPetsTable() {
        Pet[] pets = manager.getPets();
        String[] columns = { "ID", "Name", "Species", "Age", "Health", "Adopted", "ShelterId" };
        Object[][] rows = new Object[pets.length][7];

        for (int i = 0; i < pets.length; i++) {
            if (pets[i] != null) {
                rows[i][0] = pets[i].getId();
                rows[i][1] = pets[i].getName();
                rows[i][2] = pets[i].getSpecies();
                rows[i][3] = pets[i].getAge();
                rows[i][4] = pets[i].getHealthStatus();
                rows[i][5] = pets[i].isAdopted();
                rows[i][6] = pets[i].getShelterId();
            }
        }

        showDetailTable("Total Pets", columns, rows);
    }

    // Show Adopters table
    private void showAdoptersTable() {
        Adopter[] adopters = manager.getAdopters();
        String[] columns = { "ID", "Name", "Phone", "Email" };
        Object[][] rows = new Object[adopters.length][4];

        for (int i = 0; i < adopters.length; i++) {
            if (adopters[i] != null) {
                rows[i][0] = adopters[i].getId();
                rows[i][1] = adopters[i].getName();
                rows[i][2] = adopters[i].getPhone();
                rows[i][3] = adopters[i].getEmail();
            }
        }

        showDetailTable("Total Adopters", columns, rows);
    }

    // Show Shelters table
    private void showSheltersTable() {
        Shelter[] shelters = manager.getShelters();
        String[] columns = { "ID", "Name", "Location", "Phone" };
        Object[][] rows = new Object[shelters.length][4];

        for (int i = 0; i < shelters.length; i++) {
            if (shelters[i] != null) {
                rows[i][0] = shelters[i].getId();
                rows[i][1] = shelters[i].getName();
                rows[i][2] = shelters[i].getLocation();
                rows[i][3] = shelters[i].getPhone();
            }
        }

        showDetailTable("Total Shelters", columns, rows);
    }

    // Show Adoptions table
    private void showAdoptionsTable() {
        Adoption[] adoptions = manager.getAdoptions();
        String[] columns = { "ID", "PetId", "AdopterId", "Date", "Status" };
        Object[][] rows = new Object[adoptions.length][5];

        for (int i = 0; i < adoptions.length; i++) {
            if (adoptions[i] != null) {
                rows[i][0] = adoptions[i].getId();
                rows[i][1] = adoptions[i].getPetId();
                rows[i][2] = adoptions[i].getAdopterId();
                rows[i][3] = adoptions[i].getDate();
                rows[i][4] = adoptions[i].getStatus();
            }
        }

        showDetailTable("Total Adoptions", columns, rows);
    }

    // Show Available Pets table
    private void showAvailablePetsTable() {
        Pet[] availablePets = manager.getAvailablePets();
        String[] columns = { "ID", "Name", "Species", "Age", "Health", "Adopted", "ShelterId" };
        Object[][] rows = new Object[availablePets.length][7];

        for (int i = 0; i < availablePets.length; i++) {
            if (availablePets[i] != null) {
                rows[i][0] = availablePets[i].getId();
                rows[i][1] = availablePets[i].getName();
                rows[i][2] = availablePets[i].getSpecies();
                rows[i][3] = availablePets[i].getAge();
                rows[i][4] = availablePets[i].getHealthStatus();
                rows[i][5] = availablePets[i].isAdopted();
                rows[i][6] = availablePets[i].getShelterId();
            }
        }

        showDetailTable("Available Pets", columns, rows);
    }

    // Generic method to show detail table in a new JFrame
    private void showDetailTable(String title, String[] columns, Object[][] rows) {
        JFrame detailFrame = new JFrame(title);
        detailFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        detailFrame.setSize(900, 500);
        detailFrame.setLocationRelativeTo(null);
        detailFrame.setResizable(true);

        DefaultTableModel tableModel = new DefaultTableModel(rows, columns);
        JTable table = new JTable(tableModel);
        table.setFont(FontPalette.BODY_FONT);
        table.setRowHeight(25);
        table.setEnabled(false);

        JScrollPane scrollPane = new JScrollPane(table);
        detailFrame.add(scrollPane, BorderLayout.CENTER);

        detailFrame.setVisible(true);
    }

}

/**
 * Manage Adoptions Window - Admin interface for reviewing and updating adoption
 * statuses.
 */
class ManageAdoptionsWindow extends JFrame {
    private SystemManager manager;

    public ManageAdoptionsWindow(SystemManager manager, AdminDashboard adminDashboard) {
        this.manager = manager;

        setTitle("Manage Adoptions");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ColorPalette.HEADER_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel titleLabel = new JLabel("Manage Adoption Requests");
        titleLabel.setFont(FontPalette.HEADER_FONT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Table with adoptions
        DefaultTableModel tableModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Only the "New Status" column (index 5) is editable
                return column == 5;
            }
        };

        tableModel.setColumnIdentifiers(
                new String[] { "ID", "Pet Name", "Adopter Name", "Date", "Status", "New Status" });

        // Populate table with adoption data
        Adoption[] adoptions = manager.getAdoptions();
        for (int i = 0; i < adoptions.length; i++) {
            Adoption adoption = adoptions[i];
            if (adoption != null) {
                Pet pet = findPetById(adoption.getPetId());
                User adopter = findUserById(adoption.getAdopterId());

                String petName = (pet != null) ? pet.getName() : "Unknown";
                String adopterName = (adopter != null) ? adopter.getUsername() : "Unknown";

                tableModel.addRow(new Object[] { adoption.getId(), petName, adopterName, adoption.getDate(),
                        adoption.getStatus(), adoption.getStatus() });
            }
        }

        JTable adoptionsTable = new JTable(tableModel);
        adoptionsTable.setFont(FontPalette.BODY_FONT);
        adoptionsTable.setRowHeight(25);

        // Set up combo box for New Status column
        javax.swing.table.TableColumn newStatusColumn = adoptionsTable.getColumnModel().getColumn(5);
        JComboBox<String> statusCombo = new JComboBox<String>(new String[] { "REQUESTED", "APPROVED", "REJECTED" });
        newStatusColumn.setCellEditor(new javax.swing.DefaultCellEditor(statusCombo));

        JScrollPane scrollPane = new JScrollPane(adoptionsTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Save button
        JPanel btnPanel = new JPanel(new BorderLayout());
        btnPanel.setBackground(ColorPalette.FOOTER_COLOR);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(15, 50, 15, 50));

        JButton saveBtn = new JButton("Save Changes");
        saveBtn.setFont(FontPalette.BODY_FONT);
        saveBtn.setPreferredSize(new Dimension(160, 40));
        saveBtn.setFocusPainted(false);
        saveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                // Stop editing any cell
                if (adoptionsTable.isEditing()) {
                    adoptionsTable.getCellEditor().stopCellEditing();
                }

                // Update adoption statuses using the new centralized method
                boolean hasError = false;

                for (int row = 0; row < tableModel.getRowCount(); row++) {
                    int adoptionId = (int) tableModel.getValueAt(row, 0);
                    String newStatus = (String) tableModel.getValueAt(row, 5);

                    try {
                        manager.updateAdoptionStatus(adoptionId, newStatus);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(ManageAdoptionsWindow.this,
                                "Error updating adoption " + adoptionId + ": " + ex.getMessage(), "Error",
                                JOptionPane.ERROR_MESSAGE);
                        hasError = true;
                        break;
                    }
                }

                if (!hasError) {
                    // Refresh admin dashboard
                    adminDashboard.refreshDashboardCounts();

                    JOptionPane.showMessageDialog(ManageAdoptionsWindow.this, "Adoption statuses updated and saved!",
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        btnPanel.add(saveBtn, BorderLayout.EAST);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private Pet findPetById(int petId) {
        Pet[] pets = manager.getPets();
        for (int i = 0; i < pets.length; i++) {
            Pet p = pets[i];
            if (p != null && p.getId() == petId) {
                return p;
            }
        }
        return null;
    }

    private User findUserById(int userId) {
        User[] users = manager.getUsers();
        for (int i = 0; i < users.length; i++) {
            User u = users[i];
            if (u != null && u.getId() == userId) {
                return u;
            }
        }
        return null;
    }
}

/**
 * My Requests Window - Shows adoption requests for the logged-in adopter.
 */
class MyRequestsWindow extends JFrame {
    private SystemManager manager;

    public MyRequestsWindow(SystemManager manager, User currentUser) {
        this.manager = manager;

        setTitle("My Adoption Requests");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ColorPalette.HEADER_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel titleLabel = new JLabel("My Adoption Requests");
        titleLabel.setFont(FontPalette.HEADER_FONT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Table with user's adoption requests
        DefaultTableModel tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(new String[] { "ID", "Pet Name", "Shelter", "Date", "Status" });

        // Populate table with adoption data for this user
        Adoption[] adoptions = manager.getAdoptions();
        for (int i = 0; i < adoptions.length; i++) {
            Adoption adoption = adoptions[i];
            if (adoption != null && adoption.getAdopterId() == currentUser.getId()) {
                Pet pet = findPetById(adoption.getPetId());
                Shelter shelter = findShelterById(pet != null ? pet.getShelterId() : -1);

                String petName = (pet != null) ? pet.getName() : "Unknown";
                String shelterName = (shelter != null) ? shelter.getName() : "Unknown";

                tableModel.addRow(new Object[] { adoption.getId(), petName, shelterName, adoption.getDate(),
                        adoption.getStatus() });
            }
        }

        JTable requestsTable = new JTable(tableModel);
        requestsTable.setFont(FontPalette.BODY_FONT);
        requestsTable.setRowHeight(25);
        requestsTable.setEnabled(false); // Make table read-only

        JScrollPane scrollPane = new JScrollPane(requestsTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(ColorPalette.FOOTER_COLOR);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(15, 50, 15, 50));

        JButton closeBtn = new JButton("Close");
        closeBtn.setFont(FontPalette.BODY_FONT);
        closeBtn.setPreferredSize(new Dimension(160, 40));
        closeBtn.setFocusPainted(false);
        closeBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                dispose();
            }
        });

        footerPanel.add(closeBtn, BorderLayout.EAST);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private Pet findPetById(int petId) {
        Pet[] pets = manager.getPets();
        for (int i = 0; i < pets.length; i++) {
            Pet p = pets[i];
            if (p != null && p.getId() == petId) {
                return p;
            }
        }
        return null;
    }

    private Shelter findShelterById(int shelterId) {
        Shelter[] shelters = manager.getShelters();
        for (int i = 0; i < shelters.length; i++) {
            Shelter s = shelters[i];
            if (s != null && s.getId() == shelterId) {
                return s;
            }
        }
        return null;
    }
}
