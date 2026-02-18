# Military Weapons Management System

A comprehensive menu-driven application for managing military weapons inventory using Java JDBC and MySQL.

## Features

- ✅ Add new weapons to the inventory
- ✅ Update existing weapon information
- ✅ Delete weapons from the system
- ✅ View all weapons in the database
- ✅ Search weapons by name, type, or serial number
- ✅ View weapons by status (Available, In Use, Maintenance, Retired)
- ✅ View statistics and reports
- ✅ Complete CRUD operations

## Prerequisites

Before running this application, ensure you have:

1. **Java Development Kit (JDK)** - Version 11 or higher
2. **MySQL Server** - Version 5.7 or higher (or MySQL 8.0+)
3. **Maven** - For dependency management (optional, but recommended)
4. **MySQL Connector/J** - JDBC driver for MySQL

## Database Setup

1. **Start MySQL Server**
   ```bash
   # On Windows (if MySQL is installed as a service, it should start automatically)
   # Or use MySQL Workbench/Command Line
   ```

2. **Create the Database**
   - Open MySQL Command Line Client or MySQL Workbench
   - Run the SQL script located at `database/schema.sql`:
   ```sql
   source database/schema.sql
   ```
   Or manually execute the SQL commands in the file.

3. **Verify Database Creation**
   ```sql
   USE military_weapons_db;
   SHOW TABLES;
   SELECT * FROM weapons;
   ```

## Configuration

### Database Connection Settings

Edit the database connection details in `src/main/java/com/military/weapons/util/DatabaseConnection.java`:

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/military_weapons_db";
private static final String DB_USERNAME = "root";
private static final String DB_PASSWORD = "your_mysql_password"; // Change this
```

**Important:** Update the `DB_PASSWORD` with your MySQL root password.

## Building and Running

### Using Maven (Recommended)

1. **Install Dependencies**
   ```bash
   mvn clean install
   ```

2. **Run the Application**
   ```bash
   mvn exec:java
   ```
   Or:
   ```bash
   mvn compile exec:java
   ```

### Using Command Line (Without Maven)

1. **Download MySQL Connector/J**
   - Download from: https://dev.mysql.com/downloads/connector/j/
   - Extract the JAR file (e.g., `mysql-connector-j-8.0.33.jar`)

2. **Compile the Java Files**
   ```bash
   javac -cp "path/to/mysql-connector-j-8.0.33.jar" src/main/java/com/military/weapons/**/*.java
   ```

3. **Run the Application**
   ```bash
   java -cp "path/to/mysql-connector-j-8.0.33.jar;src/main/java" com.military.weapons.Main
   ```

   **Note:** On Linux/Mac, use `:` instead of `;` in the classpath.

## Project Structure

```
shubhamproject/
├── database/
│   └── schema.sql                 # Database schema and sample data
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── military/
│                   └── weapons/
│                       ├── Main.java              # Main application with menu
│                       ├── dao/
│                       │   └── WeaponDAO.java     # Data Access Object
│                       ├── model/
│                       │   └── Weapon.java        # Weapon entity/model
│                       └── util/
│                           └── DatabaseConnection.java  # DB connection utility
├── pom.xml                       # Maven configuration
└── README.md                     # This file
```

## Usage Guide

### Main Menu Options

1. **Add New Weapon**
   - Enter weapon details including name, type, serial number, manufacturer, caliber, quantity, status, location, and acquisition date.

2. **Update Weapon**
   - Enter the weapon ID and update any fields you want to change.

3. **Delete Weapon**
   - Enter the weapon ID and confirm deletion.

4. **View All Weapons**
   - Displays all weapons in the database with complete details.

5. **Search Weapons**
   - Search by name, type, or serial number.

6. **View Weapon by ID**
   - Enter a weapon ID to view its details.

7. **View Weapons by Status**
   - Filter weapons by status (Available, In Use, Maintenance, Retired).

8. **View Statistics**
   - Display total weapon count and breakdown by status.

## Database Schema

### Weapons Table

| Column | Type | Description |
|--------|------|-------------|
| weapon_id | INT | Primary Key, Auto Increment |
| weapon_name | VARCHAR(100) | Name of the weapon |
| weapon_type | VARCHAR(50) | Type (Assault Rifle, Pistol, etc.) |
| serial_number | VARCHAR(50) | Unique serial number |
| manufacturer | VARCHAR(100) | Manufacturer name |
| caliber | VARCHAR(20) | Caliber/ammunition type |
| quantity | INT | Number of units |
| status | VARCHAR(20) | Available/In Use/Maintenance/Retired |
| location | VARCHAR(100) | Storage location |
| date_acquired | DATE | Acquisition date |
| last_maintenance_date | DATE | Last maintenance date |
| notes | TEXT | Additional notes |
| created_at | TIMESTAMP | Record creation timestamp |
| updated_at | TIMESTAMP | Last update timestamp |

## Troubleshooting

### Common Issues

1. **Connection Error**
   - Ensure MySQL server is running
   - Verify database credentials in `DatabaseConnection.java`
   - Check if database `military_weapons_db` exists

2. **ClassNotFoundException: com.mysql.cj.jdbc.Driver**
   - Ensure MySQL Connector/J is in the classpath
   - If using Maven, run `mvn clean install` to download dependencies

3. **SQL Syntax Errors**
   - Ensure MySQL version is 5.7+ or 8.0+
   - Check if the schema.sql was executed correctly

4. **Port Already in Use**
   - Change MySQL port in connection URL if default 3306 is occupied

## Sample Data

The `schema.sql` file includes sample weapons data for testing:
- M4A1 Carbine
- M16A4
- M249 SAW
- M9 Pistol
- M24 Sniper Rifle

## Security Notes

⚠️ **Important:** This is a demonstration project. For production use:
- Use connection pooling
- Implement proper authentication and authorization
- Use prepared statements (already implemented)
- Encrypt sensitive data
- Use environment variables or configuration files for database credentials
- Implement proper error handling and logging

## License

This project is for educational purposes.

## Author

Created as a demonstration project for military weapons management system.

## Support

For issues or questions, please check:
1. MySQL server status
2. Database connection settings
3. Java version compatibility
4. MySQL Connector/J version compatibility
