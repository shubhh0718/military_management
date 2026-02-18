package com.military.weapons.dao;

import com.military.weapons.model.Weapon;
import com.military.weapons.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Weapon operations
 * Handles all database operations related to weapons
 */
public class WeaponDAO {
    
    /**
     * Add a new weapon to the database
     */
    public boolean addWeapon(Weapon weapon) {
        String sql = "INSERT INTO weapons (weapon_name, weapon_type, serial_number, manufacturer, " +
                     "caliber, quantity, status, location, date_acquired, last_maintenance_date, notes) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, weapon.getWeaponName());
            pstmt.setString(2, weapon.getWeaponType());
            pstmt.setString(3, weapon.getSerialNumber());
            pstmt.setString(4, weapon.getManufacturer());
            pstmt.setString(5, weapon.getCaliber());
            pstmt.setInt(6, weapon.getQuantity());
            pstmt.setString(7, weapon.getStatus());
            pstmt.setString(8, weapon.getLocation());
            pstmt.setDate(9, weapon.getDateAcquired());
            pstmt.setDate(10, weapon.getLastMaintenanceDate());
            pstmt.setString(11, weapon.getNotes());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding weapon: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Update an existing weapon
     */
    public boolean updateWeapon(Weapon weapon) {
        String sql = "UPDATE weapons SET weapon_name=?, weapon_type=?, serial_number=?, " +
                     "manufacturer=?, caliber=?, quantity=?, status=?, location=?, " +
                     "date_acquired=?, last_maintenance_date=?, notes=? WHERE weapon_id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, weapon.getWeaponName());
            pstmt.setString(2, weapon.getWeaponType());
            pstmt.setString(3, weapon.getSerialNumber());
            pstmt.setString(4, weapon.getManufacturer());
            pstmt.setString(5, weapon.getCaliber());
            pstmt.setInt(6, weapon.getQuantity());
            pstmt.setString(7, weapon.getStatus());
            pstmt.setString(8, weapon.getLocation());
            pstmt.setDate(9, weapon.getDateAcquired());
            pstmt.setDate(10, weapon.getLastMaintenanceDate());
            pstmt.setString(11, weapon.getNotes());
            pstmt.setInt(12, weapon.getWeaponId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating weapon: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete a weapon by ID
     */
    public boolean deleteWeapon(int weaponId) {
        String sql = "DELETE FROM weapons WHERE weapon_id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, weaponId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting weapon: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get weapon by ID
     */
    public Weapon getWeaponById(int weaponId) {
        String sql = "SELECT * FROM weapons WHERE weapon_id=?";
        Weapon weapon = null;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, weaponId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                weapon = mapResultSetToWeapon(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting weapon by ID: " + e.getMessage());
        }
        
        return weapon;
    }
    
    /**
     * Get weapon by serial number
     */
    public Weapon getWeaponBySerialNumber(String serialNumber) {
        String sql = "SELECT * FROM weapons WHERE serial_number=?";
        Weapon weapon = null;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, serialNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                weapon = mapResultSetToWeapon(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting weapon by serial number: " + e.getMessage());
        }
        
        return weapon;
    }
    
    /**
     * Get all weapons
     */
    public List<Weapon> getAllWeapons() {
        String sql = "SELECT * FROM weapons ORDER BY weapon_id";
        List<Weapon> weapons = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                weapons.add(mapResultSetToWeapon(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all weapons: " + e.getMessage());
        }
        
        return weapons;
    }
    
    /**
     * Search weapons by name
     */
    public List<Weapon> searchWeaponsByName(String name) {
        String sql = "SELECT * FROM weapons WHERE weapon_name LIKE ? ORDER BY weapon_id";
        List<Weapon> weapons = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + name + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                weapons.add(mapResultSetToWeapon(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error searching weapons: " + e.getMessage());
        }
        
        return weapons;
    }
    
    /**
     * Search weapons by type
     */
    public List<Weapon> searchWeaponsByType(String type) {
        String sql = "SELECT * FROM weapons WHERE weapon_type LIKE ? ORDER BY weapon_id";
        List<Weapon> weapons = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + type + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                weapons.add(mapResultSetToWeapon(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error searching weapons by type: " + e.getMessage());
        }
        
        return weapons;
    }
    
    /**
     * Get weapons by status
     */
    public List<Weapon> getWeaponsByStatus(String status) {
        String sql = "SELECT * FROM weapons WHERE status=? ORDER BY weapon_id";
        List<Weapon> weapons = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                weapons.add(mapResultSetToWeapon(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting weapons by status: " + e.getMessage());
        }
        
        return weapons;
    }
    
    /**
     * Get total count of weapons
     */
    public int getTotalWeaponCount() {
        String sql = "SELECT COUNT(*) as total FROM weapons";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt("total");
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting weapon count: " + e.getMessage());
        }
        
        return 0;
    }
    
    /**
     * Helper method to map ResultSet to Weapon object
     */
    private Weapon mapResultSetToWeapon(ResultSet rs) throws SQLException {
        Weapon weapon = new Weapon();
        weapon.setWeaponId(rs.getInt("weapon_id"));
        weapon.setWeaponName(rs.getString("weapon_name"));
        weapon.setWeaponType(rs.getString("weapon_type"));
        weapon.setSerialNumber(rs.getString("serial_number"));
        weapon.setManufacturer(rs.getString("manufacturer"));
        weapon.setCaliber(rs.getString("caliber"));
        weapon.setQuantity(rs.getInt("quantity"));
        weapon.setStatus(rs.getString("status"));
        weapon.setLocation(rs.getString("location"));
        weapon.setDateAcquired(rs.getDate("date_acquired"));
        weapon.setLastMaintenanceDate(rs.getDate("last_maintenance_date"));
        weapon.setNotes(rs.getString("notes"));
        return weapon;
    }
}
