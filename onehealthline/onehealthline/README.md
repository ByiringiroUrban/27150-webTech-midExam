# One Health Line – Spring Boot Exam Project

This project demonstrates Spring Boot, Spring Data JPA, and relational database mappings for an online health appointment system.

It is designed to cover the following exam requirements:

- ERD with at least 5 tables
- Save `Location`
- Sorting and Pagination
- Many-to-Many, One-to-Many, One-to-One relationships
- `existsBy()` usage
- Retrieve users by province code or name

In addition, it includes **validation**, **role-based user filtering**, and **global error handling** as small innovations.

---

## 1. Technology Stack

- Java (JDK 17 or compatible)
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven (Maven Wrapper included: `mvnw`)

---

## 2. Database Setup (PostgreSQL)

The project is configured in `src/main/resources/application.properties`:

```properties
server.port=8081

spring.datasource.url=jdbc:postgresql://localhost:5432/healthline_db
spring.datasource.username=postgres
spring.datasource.password=10012

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

### Steps

1. **Create database**

```sql
CREATE DATABASE healthline_db;
```

2. **Create/update user** (if needed)

```sql
CREATE USER postgres WITH PASSWORD '10012';
GRANT ALL PRIVILEGES ON DATABASE healthline_db TO postgres;
```

3. Adjust username/password in `application.properties` if your local PostgreSQL user is different.

---

## 3. Running the Application

From the project root (`onehealthline/onehealthline`), run:

```bash
# On Linux/Mac
./mvnw spring-boot:run

# On Windows PowerShell
./mvnw.cmd spring-boot:run
```

The application will start on:

- Base URL: `http://localhost:8081`

> Note: `./mvnw test` may fail on some JDK versions due to Lombok/Javac warnings, but this does **not** affect running the application with `spring-boot:run`.

---

## 4. Core Entities and Relationships (ERD Summary)

- `User` (table `users`)
  - Fields: `id`, `name`, `email`, `phone`, `role`, `location_id`
  - Relationships:
    - Many-to-One `Location`
    - Many-to-Many `Specialty` (join table `user_specialties`)
    - One-to-One `Profile` (via `Profile.user`)
- `Location` (table `locations`)
  - Fields: `id`, `provinceCode`, `provinceName`, `district`, `sector`, `cell`, `village`
- `Profile` (table `profiles`)
  - Fields: `id`, `bloodType`, `allergies`, `medicalHistory`, `emergencyContact`, `user_id`
  - One-to-One with `User`
- `Specialty` (table `specialties`)
  - Fields: `id`, `name`, `description`
  - Many-to-Many with `User`
- `Appointment` (table `appointments`)
  - Fields: `id`, `appointmentDate`, `status`, `notes`, `patient_id`, `doctor_id`
  - Many-to-One to `User` (patient, doctor)

You can draw the ERD based on this summary for your report.

---

## 5. Validation and Error Handling (Innovation)

### 5.1 Validation

The following entities use `jakarta.validation` annotations:

- `User`
  - `name`, `email`, `phone`, `role` have `@NotBlank`
  - `email` also has `@Email`
- `Location`
  - `provinceCode`, `provinceName` have `@NotBlank`
- `Specialty`
  - `name` has `@NotBlank`

Controllers use `@Valid @RequestBody` to trigger validation:

- `POST /api/users`
- `POST /api/locations`
- `POST /api/specialties`
- `POST /api/profiles/user/{userId}`

### 5.2 Global Error Handling

`GlobalExceptionHandler` (annotated with `@RestControllerAdvice`) catches `MethodArgumentNotValidException` and returns a clear JSON error response:

```json
{
  "fieldName": "error message"
}
```

This makes validation errors easy to understand during testing and viva.

---

## 6. Testing the APIs (by Exam Requirement)

All examples below assume base URL: `http://localhost:8081`.

You can use Postman, Insomnia, or `curl`.

### 6.1 Save Location (Requirement #2)

**Endpoint**

- `POST /api/locations`

**Sample Request (JSON)**

```json
{
  "provinceCode": "KG",
  "provinceName": "Kigali City",
  "district": "Gasabo",
  "sector": "Remera",
  "cell": "Some Cell",
  "village": "Some Village"
}
```

If any required field is missing, you will get a `400 Bad Request` with a message such as:

```json
{
  "provinceCode": "Province code is required"
}
```

---

### 6.2 Create User and Assign Location

1. **Create a User**

- `POST /api/users`

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "0780000000",
  "role": "PATIENT",
  "location": {
    "id": 1
  }
}
```

2. **Get all users**

- `GET /api/users`

3. **Get user by ID**

- `GET /api/users/1`

---

### 6.3 Sorting and Pagination (Requirement #3)

#### Users – Pagination only

- `GET /api/users/page?page=0&size=5`

Returns `Page<User>` with:
- `content`: list of users
- `totalElements`, `totalPages`, etc.

#### Users – Pagination + Sorting

- `GET /api/users/page/sorted?page=0&size=5&sortBy=name&direction=asc`

Change:
- `sortBy` to `email`, `id`, etc.
- `direction` to `desc` for reverse order.

#### Appointments – Pagination + Sorting

- `GET /api/appointments/page?page=0&size=5&sortBy=appointmentDate`

---

### 6.4 Many-to-Many (User–Specialty) (Requirement #4)

1. **Create Specialty**

- `POST /api/specialties`

```json
{
  "name": "Cardiology",
  "description": "Heart specialist"
}
```

2. **Assign Specialty to User (doctor)**

- `POST /api/users/{userId}/specialties/{specialtyId}`  
  Example: `/api/users/2/specialties/1`

3. **Fetch User**

- `GET /api/users/2`  
  Check that `specialties` includes the assigned specialty.

---

### 6.5 One-to-Many (User–Appointment) (Requirement #5)

1. **Create Appointment**

- `POST /api/appointments?patientId=1&doctorId=2`

```json
{
  "appointmentDate": "2026-03-10T10:30:00",
  "status": "PENDING",
  "notes": "First consultation"
}
```

2. **Get appointments for a patient**

- `GET /api/appointments/patient/1`

3. **Get appointments for a doctor**

- `GET /api/appointments/doctor/2`

---

### 6.6 One-to-One (User–Profile) (Requirement #6)

1. **Create Profile for a User**

- `POST /api/profiles/user/1`

```json
{
  "bloodType": "O+",
  "allergies": "None",
  "medicalHistory": "No major conditions",
  "emergencyContact": "Jane Doe - 0781234567"
}
```

2. **Get Profile by User ID**

- `GET /api/profiles/user/1`

---

### 6.7 `existsBy()` Methods (Requirement #7)

#### Check if User Email Exists

- `GET /api/users/exists?email=john@example.com`  
  Returns `true` or `false`.

#### Check if Province Code Exists

- `GET /api/locations/exists/KG`

#### Check if Profile Exists for User

- `GET /api/profiles/exists/user/1`

---

### 6.8 Users by Province Code or Name (Requirement #8)

- By **province code** (e.g. `KG`):

  - `GET /api/users/province?code=KG`

- By **province name** (e.g. `Kigali City`):

  - `GET /api/users/province?name=Kigali City`

The repository methods `findByLocationProvinceCode` and `findByLocationProvinceName` use property navigation to join `users` and `locations` tables.

---

### 6.9 Users by Role (Innovation)

The project also demonstrates filtering users by role (`PATIENT` or `DOCTOR`) with pagination:

- `GET /api/users/role/DOCTOR?page=0&size=5`
- `GET /api/users/role/PATIENT?page=0&size=5`

This uses `UserRepository.findByRole(role, pageable)` and shows how to combine **filtering** with **pagination**.

---

## 7. Viva Preparation Notes

You can briefly explain:

- How each relationship is mapped (`@OneToOne`, `@ManyToOne`, `@ManyToMany` and `@JoinColumn` / `@JoinTable`).
- How pagination and sorting work using `Pageable`, `PageRequest`, and `Sort`.
- How `existsBy...` generates efficient `SELECT count(*) > 0` style queries.
- How the province filtering works via nested property methods in Spring Data JPA.
- How validation and the global exception handler work together to produce clean error responses.

Use the code comments in the project and this README as speaking notes during the viva.

