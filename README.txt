
Thoga Kade - Shop Management System (JavaFX + JDBC + MySQL) - Beginner Version
==============================================================================
This is a simple JavaFX desktop application for managing customers and items,
using MySQL via JDBC. It follows basic OOP and beginner-friendly code style.

▶ Features
- Customer Management: Add, View, Update, Delete
- Item Management: Add, View, Update, Delete
- TableView displays data; select a row to edit/delete
- Simple validation and clear form

▶ Requirements
- JDK 17 (or 11+)
- JavaFX SDK (if your JDK doesn't bundle JavaFX)
- MySQL Server (8.x recommended)
- MySQL Connector/J (JDBC driver) added to your project classpath

▶ Database Setup
1) Open MySQL and run the SQL script: db.sql
   This will create the database `thogakade` with `customers` and `items` tables and sample data.

2) Update database credentials in: src/thogakade/dao/DBConnection.java
   Default values:
     URL: jdbc:mysql://localhost:3306/thogakade?useSSL=false&serverTimezone=UTC
     USER: root
     PASS: (empty - set your password)

▶ Run
- Compile and run Main.java from your IDE.
- Make sure JavaFX modules are added to VM options if needed, e.g.:
  --module-path "path/to/javafx/lib" --add-modules javafx.controls,javafx.fxml

▶ Folder Structure
src/
  thogakade/
    model/ (POJOs for Customer, Item)
    dao/   (DBConnection, DAOs for Customer & Item)
    ui/    (MainApp - builds the UI with two tabs)
  Main.java

▶ Notes
- Code is intentionally simple (beginner-friendly) with clear comments.
- No FXML used to reduce setup complexity; UI is created in Java code.
- You can refactor to FXML later if desired.
- If your institute requires a zip of the project and the SQL script, submit this zip as-is.

Good luck!
