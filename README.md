# Student Management System — JPA/Hibernate Mini Project

A simple CRUD (Create, Read, Update, Delete) console application built with
**Hibernate ORM** (JPA implementation) and **MySQL**.

## Project Structure
```
hibernate-mini-project/
├── pom.xml
└── src/main/
    ├── java/com/miniproject/
    │   ├── entity/Student.java       -> JPA Entity (maps to 'students' table)
    │   ├── dao/StudentDAO.java       -> CRUD operations (Session/Transaction)
    │   ├── util/HibernateUtil.java   -> SessionFactory singleton
    │   └── main/MainApp.java         -> Console menu to run the app
    └── resources/
        └── hibernate.cfg.xml         -> DB connection + Hibernate settings
```

## Prerequisites
- JDK 17+
- Maven (or just open in IntelliJ, which bundles Maven)
- MySQL Server running locally

## Setup Steps

1. **Open in IntelliJ**
   - `File > Open` → select the `hibernate-mini-project` folder.
   - IntelliJ will detect `pom.xml` and download dependencies automatically.

2. **Configure the database connection**
   - Open `src/main/resources/hibernate.cfg.xml`.
   - Update the `hibernate.connection.password` value with your actual MySQL root password.
   - The database `hiberdb` will be **auto-created** on first run (via `createDatabaseIfNotExist=true`), and the `students` table is auto-created by `hibernate.hbm2ddl.auto=update`.

3. **Run the project**
   - Open `MainApp.java`.
   - Right-click → `Run 'MainApp.main()'`.
   - Use the console menu to Add / View / Update / Delete students.

## How It Works (for viva/explanation)
- `Student.java` is annotated with `@Entity` and `@Table`, marking it as a JPA-mapped class.
- `hibernate.cfg.xml` tells Hibernate how to connect to MySQL and which dialect/settings to use.
- `HibernateUtil` builds a single `SessionFactory` (expensive to create, so built once).
- `StudentDAO` opens a `Session` per operation, wraps writes in a `Transaction`, and uses:
  - `session.persist()` → INSERT
  - `session.get()` → SELECT by primary key
  - `session.createQuery("from Student")` → SELECT all (HQL)
  - `session.merge()` → UPDATE
  - `session.remove()` → DELETE
- `MainApp` is a simple text menu that calls the DAO methods.

## Sample Flow to Demo
1. Choose `1` → Add a student (name, course, email).
2. Choose `2` → View all students → confirms the INSERT worked.
3. Choose `4` → Update that student's course.
4. Choose `5` → Delete the student.
5. Choose `2` again → confirms DELETE worked.

## Notes
- If you get a connection error, double check MySQL is running (`sudo service mysql start` on Linux) and the username/password in `hibernate.cfg.xml` are correct.
- `hibernate.show_sql=true` prints every generated SQL statement to the console — useful to show your professor that Hibernate is generating the queries automatically.
