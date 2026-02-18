package com.military.weapons;

import com.military.weapons.dao.WeaponDAO;
import com.military.weapons.model.Weapon;
import com.military.weapons.util.DatabaseConnection;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

/**
 * Main Application Class
 * Menu-driven Military Weapons Management System
 */
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static WeaponDAO weaponDAO = new WeaponDAO();
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  MILITARY WEAPONS MANAGEMENT SYSTEM");
        System.out.println("========================================\n");
        
        // Test database connection
        try {
            DatabaseConnection.getConnection();
        } catch (Exception e) {
            System.err.println("Failed to connect to database: " + e.getMessage());
            System.err.println("Please ensure MySQL is running and database is created.");
            return;
        }
        
        // Main menu loop
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addWeapon();
                    break;
                case 2:
                    updateWeapon();
                    break;
                case 3:
                    deleteWeapon();
                    break;
                case 4:
                    viewAllWeapons();
                    break;
                case 5:
                    searchWeapon();
                    break;
                case 6:
                    viewWeaponById();
                    break;
                case 7:
                    viewWeaponsByStatus();
                    break;
                case 8:
                    viewStatistics();
                    break;
                case 9:
                    running = false;
                    System.out.println("\nThank you for using Military Weapons Management System!");
                    break;
                default:
                    System.out.println("\nInvalid choice! Please try again.");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        DatabaseConnection.closeConnection();
        scanner.close();
    }
    
    /**
     * Display main menu
     */
    private static void displayMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Add New Weapon");
        System.out.println("2. Update Weapon");
        System.out.println("3. Delete Weapon");
        System.out.println("4. View All Weapons");
        System.out.println("5. Search Weapons");
        System.out.println("6. View Weapon by ID");
        System.out.println("7. View Weapons by Status");
        System.out.println("8. View Statistics");
        System.out.println("9. Exit");
        System.out.println("==============================");
    }
    
    /**
     * Add a new weapon
     */
    private static void addWeapon() {
        System.out.println("\n========== ADD NEW WEAPON ==========");
        
        System.out.print("Weapon Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Weapon Type (e.g., Assault Rifle, Pistol, Sniper Rifle): ");
        String type = scanner.nextLine();
        
        System.out.print("Serial Number: ");
        String serialNumber = scanner.nextLine();
        
        System.out.print("Manufacturer: ");
        String manufacturer = scanner.nextLine();
        
        System.out.print("Caliber: ");
        String caliber = scanner.nextLine();
        
        int quantity = getIntInput("Quantity: ");
        
        System.out.print("Status (Available/In Use/Maintenance/Retired): ");
        String status = scanner.nextLine();
        
        System.out.print("Location: ");
        String location = scanner.nextLine();
        
        System.out.print("Date Acquired (YYYY-MM-DD): ");
        String dateStr = scanner.nextLine();
        Date dateAcquired = null;
        if (!dateStr.isEmpty()) {
            dateAcquired = Date.valueOf(dateStr);
        }
        
        System.out.print("Last Maintenance Date (YYYY-MM-DD) or press Enter to skip: ");
        String maintenanceDateStr = scanner.nextLine();
        Date lastMaintenanceDate = null;
        if (!maintenanceDateStr.isEmpty()) {
            lastMaintenanceDate = Date.valueOf(maintenanceDateStr);
        }
        
        System.out.print("Notes (optional): ");
        String notes = scanner.nextLine();
        
        Weapon weapon = new Weapon(name, type, serialNumber, manufacturer, caliber, 
                                   quantity, status, location, dateAcquired);
        weapon.setLastMaintenanceDate(lastMaintenanceDate);
        weapon.setNotes(notes.isEmpty() ? null : notes);
        
        if (weaponDAO.addWeapon(weapon)) {
            System.out.println("\n✓ Weapon added successfully!");
        } else {
            System.out.println("\n✗ Failed to add weapon. Please check if serial number already exists.");
        }
    }
    
    /**
     * Update an existing weapon
     */
    private static void updateWeapon() {
        System.out.println("\n========== UPDATE WEAPON ==========");
        int weaponId = getIntInput("Enter Weapon ID to update: ");
        
        Weapon weapon = weaponDAO.getWeaponById(weaponId);
        if (weapon == null) {
            System.out.println("\n✗ Weapon not found!");
            return;
        }
        
        System.out.println("\nCurrent Weapon Details:");
        System.out.println(weapon);
        System.out.println("\nEnter new details (press Enter to keep current value):");
        
        System.out.print("Weapon Name [" + weapon.getWeaponName() + "]: ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) {
            weapon.setWeaponName(name);
        }
        
        System.out.print("Weapon Type [" + weapon.getWeaponType() + "]: ");
        String type = scanner.nextLine();
        if (!type.isEmpty()) {
            weapon.setWeaponType(type);
        }
        
        System.out.print("Serial Number [" + weapon.getSerialNumber() + "]: ");
        String serialNumber = scanner.nextLine();
        if (!serialNumber.isEmpty()) {
            weapon.setSerialNumber(serialNumber);
        }
        
        System.out.print("Manufacturer [" + weapon.getManufacturer() + "]: ");
        String manufacturer = scanner.nextLine();
        if (!manufacturer.isEmpty()) {
            weapon.setManufacturer(manufacturer);
        }
        
        System.out.print("Caliber [" + weapon.getCaliber() + "]: ");
        String caliber = scanner.nextLine();
        if (!caliber.isEmpty()) {
            weapon.setCaliber(caliber);
        }
        
        System.out.print("Quantity [" + weapon.getQuantity() + "]: ");
        String quantityStr = scanner.nextLine();
        if (!quantityStr.isEmpty()) {
            weapon.setQuantity(Integer.parseInt(quantityStr));
        }
        
        System.out.print("Status [" + weapon.getStatus() + "]: ");
        String status = scanner.nextLine();
        if (!status.isEmpty()) {
            weapon.setStatus(status);
        }
        
        System.out.print("Location [" + weapon.getLocation() + "]: ");
        String location = scanner.nextLine();
        if (!location.isEmpty()) {
            weapon.setLocation(location);
        }
        
        System.out.print("Date Acquired [" + weapon.getDateAcquired() + "] (YYYY-MM-DD): ");
        String dateStr = scanner.nextLine();
        if (!dateStr.isEmpty()) {
            weapon.setDateAcquired(Date.valueOf(dateStr));
        }
        
        System.out.print("Last Maintenance Date [" + weapon.getLastMaintenanceDate() + "] (YYYY-MM-DD): ");
        String maintenanceDateStr = scanner.nextLine();
        if (!maintenanceDateStr.isEmpty()) {
            weapon.setLastMaintenanceDate(Date.valueOf(maintenanceDateStr));
        }
        
        System.out.print("Notes [" + (weapon.getNotes() != null ? weapon.getNotes() : "") + "]: ");
        String notes = scanner.nextLine();
        if (!notes.isEmpty()) {
            weapon.setNotes(notes);
        }
        
        if (weaponDAO.updateWeapon(weapon)) {
            System.out.println("\n✓ Weapon updated successfully!");
        } else {
            System.out.println("\n✗ Failed to update weapon.");
        }
    }
    
    /**
     * Delete a weapon
     */
    private static void deleteWeapon() {
        System.out.println("\n========== DELETE WEAPON ==========");
        int weaponId = getIntInput("Enter Weapon ID to delete: ");
        
        Weapon weapon = weaponDAO.getWeaponById(weaponId);
        if (weapon == null) {
            System.out.println("\n✗ Weapon not found!");
            return;
        }
        
        System.out.println("\nWeapon to be deleted:");
        System.out.println(weapon);
        
        System.out.print("\nAre you sure you want to delete this weapon? (yes/no): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("yes")) {
            if (weaponDAO.deleteWeapon(weaponId)) {
                System.out.println("\n✓ Weapon deleted successfully!");
            } else {
                System.out.println("\n✗ Failed to delete weapon.");
            }
        } else {
            System.out.println("\nDeletion cancelled.");
        }
    }
    
    /**
     * View all weapons
     */
    private static void viewAllWeapons() {
        System.out.println("\n========== ALL WEAPONS ==========");
        List<Weapon> weapons = weaponDAO.getAllWeapons();
        
        if (weapons.isEmpty()) {
            System.out.println("No weapons found in the database.");
        } else {
            System.out.println("Total Weapons: " + weapons.size() + "\n");
            for (Weapon weapon : weapons) {
                System.out.println(weapon);
            }
        }
    }
    
    /**
     * Search weapons
     */
    private static void searchWeapon() {
        System.out.println("\n========== SEARCH WEAPONS ==========");
        System.out.println("1. Search by Name");
        System.out.println("2. Search by Type");
        System.out.println("3. Search by Serial Number");
        System.out.println("=====================================");
        
        int choice = getIntInput("Enter your choice: ");
        List<Weapon> weapons = null;
        
        switch (choice) {
            case 1:
                System.out.print("Enter weapon name to search: ");
                String name = scanner.nextLine();
                weapons = weaponDAO.searchWeaponsByName(name);
                break;
            case 2:
                System.out.print("Enter weapon type to search: ");
                String type = scanner.nextLine();
                weapons = weaponDAO.searchWeaponsByType(type);
                break;
            case 3:
                System.out.print("Enter serial number: ");
                String serialNumber = scanner.nextLine();
                Weapon weapon = weaponDAO.getWeaponBySerialNumber(serialNumber);
                if (weapon != null) {
                    System.out.println("\n" + weapon);
                } else {
                    System.out.println("\n✗ Weapon not found!");
                }
                return;
            default:
                System.out.println("Invalid choice!");
                return;
        }
        
        if (weapons != null) {
            if (weapons.isEmpty()) {
                System.out.println("\nNo weapons found matching your search criteria.");
            } else {
                System.out.println("\nSearch Results (" + weapons.size() + " found):\n");
                for (Weapon weapon : weapons) {
                    System.out.println(weapon);
                }
            }
        }
    }
    
    /**
     * View weapon by ID
     */
    private static void viewWeaponById() {
        System.out.println("\n========== VIEW WEAPON BY ID ==========");
        int weaponId = getIntInput("Enter Weapon ID: ");
        
        Weapon weapon = weaponDAO.getWeaponById(weaponId);
        if (weapon != null) {
            System.out.println("\n" + weapon);
        } else {
            System.out.println("\n✗ Weapon not found!");
        }
    }
    
    /**
     * View weapons by status
     */
    private static void viewWeaponsByStatus() {
        System.out.println("\n========== VIEW WEAPONS BY STATUS ==========");
        System.out.print("Enter status (Available/In Use/Maintenance/Retired): ");
        String status = scanner.nextLine();
        
        List<Weapon> weapons = weaponDAO.getWeaponsByStatus(status);
        
        if (weapons.isEmpty()) {
            System.out.println("\nNo weapons found with status: " + status);
        } else {
            System.out.println("\nWeapons with status '" + status + "' (" + weapons.size() + " found):\n");
            for (Weapon weapon : weapons) {
                System.out.println(weapon);
            }
        }
    }
    
    /**
     * View statistics
     */
    private static void viewStatistics() {
        System.out.println("\n========== STATISTICS ==========");
        
        int totalWeapons = weaponDAO.getTotalWeaponCount();
        System.out.println("Total Weapons: " + totalWeapons);
        
        List<String> statuses = List.of("Available", "In Use", "Maintenance", "Retired");
        for (String status : statuses) {
            List<Weapon> weapons = weaponDAO.getWeaponsByStatus(status);
            System.out.println(status + ": " + weapons.size());
        }
        
        List<Weapon> allWeapons = weaponDAO.getAllWeapons();
        int totalQuantity = allWeapons.stream()
                                      .mapToInt(Weapon::getQuantity)
                                      .sum();
        System.out.println("Total Quantity: " + totalQuantity);
    }
    
    /**
     * Get integer input from user
     */
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return value;
    }
}
