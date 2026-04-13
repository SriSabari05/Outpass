# Hostel Outpass Management System

Developed a console-based application to automate the hostel outpass system, replacing manual approval processes with a structured digital workflow. The system enables students to submit outpass requests with details such as reason, out-date, and return-date, while wardens can review, approve, or reject requests through role-based access control.

Implemented a login authentication module using JDBC and MySQL, supporting both student and warden roles. User credentials are validated against the database using secure query handling with PreparedStatement, ensuring protection against SQL injection. The application follows a modular architecture, separating authentication, business logic, and database operations for better maintainability and scalability.

Designed and managed a relational database schema to store user information and outpass records, ensuring data consistency and efficient retrieval. Core functionalities include creating, updating, and viewing outpass requests, along with status tracking (Pending, Approved, Rejected). Exception handling and input validation were incorporated to improve system reliability and prevent runtime errors.

Version control was maintained using Git, enabling efficient tracking of changes and organized development. The project demonstrates strong understanding of core Java, JDBC connectivity, database design, and role-based system implementation.

## Project Setup

### 1. Database Setup
1. Ensure you have a running MySQL Server.
2. Open your MySQL client and execute the `database/schema.sql` script to create the `outpass_db` database, its tables, and insert dummy data.
3. The dummy data provides two accounts:
   - Student: username=`student1`, password=`pass123`
   - Warden: username=`warden1`, password=`admin123`

### 2. Configuration
1. Open `src/main/resources/database.properties`.
2. Update `db.user` and `db.password` to match your local MySQL credentials.

### 3. Build & Run
Ensure you have Maven installed.

**Compile the project (using Maven):**
```bash
mvn clean compile
```

**Run the console application (using Maven):**
```bash
mvn exec:java
```

**Alternative: Compile & Run via standard JDK (without Maven):**
1. Download the `mysql-connector-j.jar` (v8.0+) via MySQL downloads and place it in a `lib` folder at the root of the project.
2. Compile the project:
   ```bash
   mkdir bin
   javac -d bin -sourcepath src/main/java src/main/java/com/outpass/Main.java
   ```
3. Run the project:
   ```bash
   java -cp "bin;lib/*;src/main/resources" com.outpass.Main
   ```
