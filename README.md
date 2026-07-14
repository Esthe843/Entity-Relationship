# Entity Relationships - Spring Boot Project

## 📌 Project Overview

This project demonstrates how to implement entity relationships using Spring Boot, Spring Data JPA, Hibernate, and MySQL.

The application manages customers and addresses using a **Many-to-Many** relationship.

---

## 🚀 Technologies Used

- Java 25
- Spring Boot 4.0.6
- Spring Data JPA
- Hibernate ORM
- MySQL 8
- Lombok
- ModelMapper
- Maven
- Postman

---

## 📂 Project Structure

```text
src/main/java
└── com/java/spring/entityrelationships
    ├── controller
    ├── dto
    ├── entity
    ├── enums
    ├── exception
    ├── repository
    ├── service
    └── EntityRelationshipsApplication.java
```

---

## 🗄️ Database Configuration

### Database Name

```text
entity_relationship
```

### application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/entity_relationship?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

## 🔗 Entity Relationship

### Customer ↔ Address (Many-to-Many)

- One customer can have multiple addresses.
- One address can belong to multiple customers.

### Customer Entity Mapping

```java
@ManyToMany(cascade = CascadeType.ALL)
@JoinTable(
    name = "customer_addresses",
    joinColumns = @JoinColumn(name = "customer_id"),
    inverseJoinColumns = @JoinColumn(name = "address_id")
)
private List<Address> addresses;
```

---

## 📋 Database Tables

### customers

| Column |
|----------|
| id |
| name |
| email |
| password |
| phone |
| gender |
| created_date |

### addresses

| Column |
|----------|
| id |
| street |
| city |
| state |
| country |

### customer_addresses

| Column |
|----------|
| customer_id |
| address_id |

---

## 📮 API Endpoints

### Create Customer

**POST**

```http
POST /api/customers
```

### Request Body

```json
{
    "name": "Yogesh",
    "email": "yogesh@gmail.com",
    "password": "1234",
    "phone": "9876543210",
    "gender": "MALE",
    "addresses": [
        {
            "street": "MG Road",
            "city": "Hyderabad",
            "state": "Telangana",
            "country": "India"
        }
    ]
}
```

### Success Response

**Status:** `201 Created`

```json
{
    "id": 1,
    "name": "Yogesh",
    "email": "yogesh@gmail.com"
}
```

---

## ▶️ Running the Application

### Clone the Repository

```bash
git clone <repository-url>
```

### Navigate to Project

```bash
cd entity-relationships
```

### Build the Project

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

Or run the main class:

```text
EntityRelationshipsApplication.java
```

from IntelliJ IDEA.

---

## 🧪 Testing with Postman

### Endpoint

```http
POST http://localhost:8080/api/customers
```

### Steps

1. Start the application.
2. Open Postman.
3. Select **POST**.
4. Enter the URL.
5. Go to **Body → raw → JSON**.
6. Paste the sample request body.
7. Click **Send**.

---

## 📚 Key Concepts Learned

- Spring Boot Project Setup
- REST API Development
- DTO Pattern
- Service Layer Architecture
- Spring Data JPA Repositories
- Hibernate Entity Relationships
- Many-to-Many Mapping
- ModelMapper Usage
- Exception Handling
- MySQL Integration
- API Testing using Postman

---

## 👨‍💻 Author

**Saddala Yogesh**



---

## 📄 License

This project is intended for learning and educational purposes.
