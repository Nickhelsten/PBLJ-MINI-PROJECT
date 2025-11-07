# Mini Project (PBLJ): Online Student Management System — Spring + Hibernate (Console)

This project demonstrates:
- **Dependency Injection** using Spring (Java-based config)
- **CRUD with Hibernate ORM** for Student & Course
- **Transaction Management** for fee **payment** and **refund** using `@Transactional`
- **Spring + Hibernate integration** with layered architecture (DAO, Service, Config)

## ✅ Tech Assumptions (Nimbus / BYTEXL)
- Java 17 (or 11+)
- MySQL 8 (username: `root`, password: `root`)
- JARs placed in `~/MY-PROJECT/libs`:
  - spring-context, spring-orm, spring-tx
  - hibernate-core, hibernate-commons-annotations, javax.persistence-api
  - mysql-connector-j, jboss-logging
- Run from `~/MY-PROJECT` adding `libs/*` to your classpath

## 📦 Project Layout
```
OnlineStudentManagement/
├─ src/com/example/model/{Student.java, Course.java, Payment.java}
├─ src/com/example/dao/{StudentDAO.java, CourseDAO.java, PaymentDAO.java}
├─ src/com/example/service/{StudentService.java, FeeService.java}
├─ src/com/example/config/AppConfig.java
├─ src/com/example/MainApp.java
└─ (no XML — Java-based Spring config)
```

## 🗄️ MySQL Setup
```sql
CREATE DATABASE osmdb;
USE osmdb;

CREATE TABLE courses (
  course_id INT AUTO_INCREMENT PRIMARY KEY,
  course_name VARCHAR(100) NOT NULL,
  duration INT NOT NULL
);

CREATE TABLE students (
  student_id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  balance DOUBLE NOT NULL DEFAULT 0,
  course_id INT,
  CONSTRAINT fk_course FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

CREATE TABLE payments (
  payment_id INT AUTO_INCREMENT PRIMARY KEY,
  student_id INT NOT NULL,
  amount DOUBLE NOT NULL,
  type VARCHAR(10) NOT NULL, -- PAYMENT or REFUND
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_student FOREIGN KEY (student_id) REFERENCES students(student_id)
);
```

## 🧪 Compile & Run (Nimbus)
From **`~/MY-PROJECT`**:
```bash
# 1) Put these sources in ~/OnlineStudentManagement (or anywhere)
# 2) Compile
javac -cp "libs/*:." ~/OnlineStudentManagement/src/com/example/**/*.java

# 3) Run (note: classpath must include libs and src)
java -cp "libs/*:~/OnlineStudentManagement/src" com.example.MainApp
```

> Tip: On Windows, replace `:` with `;` in classpath.

## 🧭 Main Menu Actions
1. Add Course
2. Add Student
3. Assign Course to Student
4. List Students
5. Update Student Name
6. Delete Student
7. Pay Fees (Transactional)
8. Refund Fees (Transactional)
9. Exit
