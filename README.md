# Online Student Management System (Spring + Hibernate, JavaConfig)

## What this contains
- Spring Java-based configuration (AppConfig)
- Hibernate entity mappings for Student and FeeTransaction
- DAO + Service layers
- Transactional fee payment & refund flows

## How to run
1. Edit `src/main/resources/hibernate.cfg.xml` and set your DB username/password.
2. Run the SQL script `sql/create_db.sql` in your MySQL server.
3. Build & run with Maven:
   mvn compile exec:java -Dexec.mainClass="com.example.studentmgmt.MainApp"
