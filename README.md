# Student CRUD Web Application

A simple Java-based CRUD web application for managing student records.

This project was developed using:

* Java
* Spring Boot
* Spring MVC
* Maven
* Thymeleaf
* jQuery
* Spring Data JPA
* Hibernate
* Bean Validation
* H2 Database / MySQL-compatible configuration
* Bootstrap 5

The application allows users to create, view, update, and delete student records with both client-side and server-side validation.

---

## 1. Features

* Add new student
* View list of students
* Edit existing student
* Delete student
* Server-side validation using Jakarta Bean Validation
* Client-side validation using jQuery
* Thymeleaf-based UI
* Bootstrap 5 responsive layout
* H2 in-memory database for easy local development
* Maven-based build
* Unit and integration tests

---

## 2. Student Table Structure

The application is based on the following student table structure:

```sql
TABLE Student (
  id int(10) unsigned NOT NULL AUTO_INCREMENT,
  name varchar(45) NOT NULL,
  address varchar(45) DEFAULT NULL,
  gender char(1) DEFAULT 'M',
  dob datetime DEFAULT NULL,
  email varchar(45) DEFAULT NULL,
  mobile varchar(15) DEFAULT NULL,
  phone varchar(15) DEFAULT NULL,
  PRIMARY KEY (id)
);
```

In the Java application, this is mapped using a JPA `Student` entity.

---

## 3. Technology Stack

| Layer                | Technology                                |
| -------------------- | ----------------------------------------- |
| Backend              | Java, Spring Boot                         |
| Web MVC              | Spring MVC                                |
| Template Engine      | Thymeleaf                                 |
| Frontend Enhancement | jQuery                                    |
| UI Styling           | Bootstrap 5                               |
| Database Access      | Spring Data JPA, Hibernate                |
| Database             | H2 by default, MySQL supported            |
| Build Tool           | Maven                                     |
| Validation           | Jakarta Bean Validation                   |
| Testing              | JUnit, Spring Boot Test, MockMvc, Mockito |

---

## 4. Prerequisites

Before running this project, install:

### Java JDK

Recommended:

```bash
java -version
```

Example:

```text
java version "26.0.1"
```

The project targets Java 17 but can run on newer JDK versions.

### Maven

Check Maven installation:

```bash
mvn -version
```

Example:

```text
Apache Maven 3.9.16
```

### VS Code Extensions

Recommended extensions:

* Extension Pack for Java
* Spring Boot Extension Pack
* Thymeleaf Language Support
* Maven for Java

---

## 5. Project Structure

```text
studentcrud
│
├── src
│   ├── main
│   │   ├── java/com/example/studentcrud
│   │   │   ├── controller
│   │   │   │   └── StudentController.java
│   │   │   ├── entity
│   │   │   │   └── Student.java
│   │   │   ├── repository
│   │   │   │   └── StudentRepository.java
│   │   │   ├── service
│   │   │   │   └── StudentService.java
│   │   │   └── StudentcrudApplication.java
│   │   │
│   │   └── resources
│   │       ├── static/js
│   │       │   └── student.js
│   │       ├── templates/students
│   │       │   ├── list.html
│   │       │   └── form.html
│   │       └── application.properties
│   │
│   └── test
│       └── java/com/example/studentcrud
│           └── StudentcrudApplicationTests.java
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

---

## 6. Installation Steps

### Step 1: Clone or download the project

If using Git:

```bash
git clone <repository-url>
```

Then go into the project folder:

```bash
cd studentcrud
```

If using a ZIP file, extract it and open the folder in VS Code.

---

### Step 2: Open the project in VS Code

Open VS Code, then select:

```text
File → Open Folder
```

Choose the project folder:

```text
studentcrud
```

Make sure the root folder contains:

```text
pom.xml
mvnw.cmd
src
```

---

### Step 3: Build the project

Using global Maven:

```bash
mvn clean install
```

Or using Maven Wrapper:

```bash
.\mvnw.cmd clean install
```

Expected result:

```text
BUILD SUCCESS
```

---

## 7. Running the Application

Start the application using:

```bash
.\mvnw.cmd spring-boot:run
```

Or:

```bash
mvn spring-boot:run
```

Once started, the console should show something like:

```text
Tomcat started on port 8080
Started StudentcrudApplication
```

Open the application in your browser:

```text
http://localhost:8080/students
```

---

## 8. Application URLs

| Page           | URL                                          |
| -------------- | -------------------------------------------- |
| Student List   | `http://localhost:8080/students`             |
| Add Student    | `http://localhost:8080/students/new`         |
| Edit Student   | `http://localhost:8080/students/edit/{id}`   |
| Delete Student | `http://localhost:8080/students/delete/{id}` |
| H2 Console     | `http://localhost:8080/h2-console`           |

---

## 9. H2 Database Configuration

By default, this project uses H2 in-memory database.

`src/main/resources/application.properties`

```properties
spring.application.name=studentcrud

spring.datasource.url=jdbc:h2:mem:studentdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

spring.thymeleaf.cache=false
```

### H2 Console Login

Open:

```text
http://localhost:8080/h2-console
```

Use:

```text
JDBC URL: jdbc:h2:mem:studentdb
User Name: sa
Password: leave blank
```

Then click **Connect**.

---

## 10. Switching to MySQL

To use MySQL instead of H2, first install and start MySQL Server.

Create a database:

```sql
CREATE DATABASE student_db;
```

Then update `application.properties`:

```properties
spring.application.name=studentcrud

spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.thymeleaf.cache=false
```

Also update `pom.xml`.

Remove or comment H2:

```xml
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
```

Add MySQL Driver:

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```

Then rebuild:

```bash
mvn clean install
```

Run again:

```bash
mvn spring-boot:run
```

---

## 11. Switching to PostgreSQL

Create a PostgreSQL database:

```sql
CREATE DATABASE student_db;
```

Update `application.properties`:

```properties
spring.application.name=studentcrud

spring.datasource.url=jdbc:postgresql://localhost:5432/student_db
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.thymeleaf.cache=false
```

Add PostgreSQL dependency to `pom.xml`:

```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>
```

Rebuild and run:

```bash
mvn clean install
mvn spring-boot:run
```

---

## 12. Validation Rules

The `Student` entity includes server-side validation.

Examples:

```java
@NotBlank(message = "Name is required")
@Size(max = 45)
private String name;

@Email(message = "Invalid email format")
@Size(max = 45)
private String email;

@Pattern(regexp = "^[0-9+\\- ]{7,15}$", message = "Invalid mobile number")
private String mobile;

@Past(message = "Date of birth must be in the past")
private LocalDate dob;
```

Validation is handled in the controller using:

```java
@PostMapping("/save")
public String save(@Valid @ModelAttribute Student student,
                   BindingResult result) {
    if (result.hasErrors()) {
        return "students/form";
    }

    service.save(student);
    return "redirect:/students";
}
```

Client-side validation is handled using jQuery in:

```text
src/main/resources/static/js/student.js
```

---

## 13. Running Tests

Run all tests:

```bash
mvn test
```

Or using Maven Wrapper:

```bash
.\mvnw.cmd test
```

Expected result:

```text
BUILD SUCCESS
```

The test suite may include:

* Spring Boot context loading test
* Repository tests
* Service tests
* Controller tests
* Validation tests

---

## 14. Building the JAR File

To package the application:

```bash
mvn clean package
```

The generated JAR file will be located in:

```text
target/studentcrud-0.0.1-SNAPSHOT.jar
```

Run the JAR:

```bash
java -jar target/studentcrud-0.0.1-SNAPSHOT.jar
```

Then open:

```text
http://localhost:8080/students
```

---

## 15. Common Issues

### Issue: `mvn` is not recognized

Install Maven or use Maven Wrapper:

```bash
.\mvnw.cmd spring-boot:run
```

### Issue: `java` is not recognized

Install JDK and configure `JAVA_HOME` and `PATH`.

### Issue: H2 Console cannot connect

Make sure the JDBC URL is:

```text
jdbc:h2:mem:studentdb
```

not:

```text
jdbc:h2:~/test
```

### Issue: Port 8080 already in use

Change the port in `application.properties`:

```properties
server.port=8081
```

Then open:

```text
http://localhost:8081/students
```

### Issue: MySQL connection failed

Check:

* MySQL Server is running
* Database exists
* Username and password are correct
* MySQL dependency exists in `pom.xml`

---

## 16. Sample Student Records

### Student 1

```text
Name: Ethan Wong
Address: 12 Jalan Bukit Bintang, Kuala Lumpur
Gender: Male
Date of Birth: 2001-05-14
Email: ethan.wong@example.com
Mobile: 0123456789
Phone: 0321456789
```

### Student 2

```text
Name: Nur Aisyah Ahmad
Address: 25 Jalan Tun Razak, Kuala Lumpur
Gender: Female
Date of Birth: 2002-11-03
Email: nur.aisyah@example.com
Mobile: 0177654321
Phone: 0378912345
```

---

## 17. Summary

This project demonstrates a complete Java CRUD web application using Spring Boot, Spring MVC, Maven, Thymeleaf, jQuery, JPA, Hibernate, and database integration.

It includes:

* Clean layered architecture
* Entity validation
* Repository-based persistence
* Thymeleaf views
* jQuery validation
* Bootstrap UI
* H2 database support
* MySQL/PostgreSQL configuration options
* Maven build and test workflow

## Application Walkthrough

![Student CRUD Demo](docs/demo.gif)
![H2_database](docs/screenshots/h2dbConnection_1.png)