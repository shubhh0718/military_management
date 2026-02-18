package com.military.weapons.model;

import java.sql.Date;

/**
 * Weapon Model Class
 * Represents a weapon entity in the system
 */
public class Weapon {
    private int weaponId;
    private String weaponName;
    private String weaponType;
    private String serialNumber;
    private String manufacturer;
    private String caliber;
    private int quantity;
    private String status;
    private String location;
    private Date dateAcquired;
    private Date lastMaintenanceDate;
    private String notes;
    
    // Constructors
    public Weapon() {
    }
    
    public Weapon(String weaponName, String weaponType, String serialNumber, 
                  String manufacturer, String caliber, int quantity, 
                  String status, String location, Date dateAcquired) {
        this.weaponName = weaponName;
        this.weaponType = weaponType;
        this.serialNumber = serialNumber;
        this.manufacturer = manufacturer;
        this.caliber = caliber;
        this.quantity = quantity;
        this.status = status;
        this.location = location;
        this.dateAcquired = dateAcquired;
    }
    
    // Getters and Setters
    public int getWeaponId() {
        return weaponId;
    }
    
    public void setWeaponId(int weaponId) {
        this.weaponId = weaponId;
    }
    
    public String getWeaponName() {
        return weaponName;
    }
    
    public void setWeaponName(String weaponName) {
        this.weaponName = weaponName;
    }
    
    public String getWeaponType() {
        return weaponType;
    }
    
    public void setWeaponType(String weaponType) {
        this.weaponType = weaponType;
    }
    
    public String getSerialNumber() {
        return serialNumber;
    }
    
    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }
    
    public String getManufacturer() {
        return manufacturer;
    }
    
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }
    
    public String getCaliber() {
        return caliber;
    }
    
    public void setCaliber(String caliber) {
        this.caliber = caliber;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public Date getDateAcquired() {
        return dateAcquired;
    }
    
    public void setDateAcquired(Date dateAcquired) {
        this.dateAcquired = dateAcquired;
    }
    
    public Date getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }
    
    public void setLastMaintenanceDate(Date lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    @Override
    public String toString() {
        return String.format(
            "Weapon ID: %d\n" +
            "Name: %s\n" +
            "Type: %s\n" +
            "Serial Number: %s\n" +
            "Manufacturer: %s\n" +
            "Caliber: %s\n" +
            "Quantity: %d\n" +
            "Status: %s\n" +
            "Location: %s\n" +
            "Date Acquired: %s\n" +
            "Last Maintenance: %s\n" +
            "Notes: %s\n" +
            "----------------------------------------",
            weaponId, weaponName, weaponType, serialNumber, manufacturer,
            caliber, quantity, status, location,
            dateAcquired != null ? dateAcquired.toString() : "N/A",
            lastMaintenanceDate != null ? lastMaintenanceDate.toString() : "N/A",
            notes != null ? notes : "None"
        );
    }
}
