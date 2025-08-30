# Portfolio API Backend - Panduan Lengkap

## PERAN DAN TUJUAN

Panduan ini akan membantu Anda membangun aplikasi backend RESTful API yang berfungsi sebagai CMS (Content Management System) untuk situs web portofolio pribadi menggunakan Java Spring Boot.

## SPESIFIKASI PROYEK

- **Nama Proyek:** Portfolio API Backend
- **Teknologi Utama:**
  - Java 17+
  - Spring Boot 3+
  - Maven sebagai build tool
  - Spring Web (untuk RESTful controllers)
  - Spring Data JPA (untuk interaksi database)
  - Database: PostgreSQL (produksi) dan H2 (development/testing)
  - Lombok (mengurangi boilerplate code)
  - Spring Security & JWT (keamanan endpoint admin)
  - Validation (validasi data request)
  - SpringDoc OpenAPI (dokumentasi API)

## STRUKTUR PROYEK

```
portfolio-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── portfolio/
│   │   │           └── api/
│   │   │               ├── PortfolioApiApplication.java
│   │   │               ├── config/
│   │   │               │   ├── SecurityConfig.java
│   │   │               │   └── OpenApiConfig.java
│   │   │               ├── controller/
│   │   │               │   ├── PublicController.java
│   │   │               │   ├── AdminController.java
│   │   │               │   └── AuthController.java
│   │   │               ├── dto/
│   │   │               │   ├── request/
│   │   │               │   └── response/
│   │   │               ├── entity/
│   │   │               │   ├── Project.java
│   │   │               │   ├── Experience.java
│   │   │               │   ├── Skill.java
│   │   │               │   ├── ContactMessage.java
│   │   │               │   └── User.java
│   │   │               ├── exception/
│   │   │               │   ├── GlobalExceptionHandler.java
│   │   │               │   └── ResourceNotFoundException.java
│   │   │               ├── repository/
│   │   │               │   ├── ProjectRepository.java
│   │   │               │   ├── ExperienceRepository.java
│   │   │               │   ├── SkillRepository.java
│   │   │               │   ├── ContactMessageRepository.java
│   │   │               │   └── UserRepository.java
│   │   │               ├── security/
│   │   │               │   ├── JwtAuthenticationFilter.java
│   │   │               │   ├── JwtTokenProvider.java
│   │   │               │   └── UserDetailsServiceImpl.java
│   │   │               └── service/
│   │   │                   ├── ProjectService.java
│   │   │                   ├── ExperienceService.java
│   │   │                   ├── SkillService.java
│   │   │                   ├── ContactMessageService.java
│   │   │                   └── AuthService.java
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── application-dev.yml
│   │       └── application-prod.yml
│   └── test/
└── pom.xml
```

---

## LANGKAH 1: INISIALISASI PROYEK

### 1.1 Membuat Proyek dengan Spring Initializr

1. Buka [start.spring.io](https://start.spring.io)
2. Pilih konfigurasi berikut:
   - **Project:** Maven
   - **Language:** Java
   - **Spring Boot:** 3.2.0 (atau versi terbaru)
   - **Group:** com.portfolio
   - **Artifact:** api
   - **Name:** portfolio-api
   - **Package name:** com.portfolio.api
   - **Packaging:** Jar
   - **Java:** 17 (atau 21)

### 1.2 Dependencies yang Diperlukan

Tambahkan dependencies berikut:
- Spring Web
- Spring Data JPA
- PostgreSQL Driver
- H2 Database
- Lombok
- Spring Security
- Validation
- Spring Boot DevTools
- Spring Boot Actuator

### 1.3 Dependencies Tambahan

Setelah download, tambahkan dependencies berikut ke `pom.xml`:

```xml
<!-- JWT -->
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.12.3</version>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-impl</artifactId>
    <version>0.12.3</version>
    <scope>runtime</scope>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-jackson</artifactId>
    <version>0.12.3</version>
    <scope>runtime</scope>
</dependency>

<!-- SpringDoc OpenAPI -->
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.2.0</version>
</dependency>
```

---

## LANGKAH 2: KONFIGURASI APLIKASI

File konfigurasi telah dibuat dengan struktur berikut:
- `application.yml` - Konfigurasi utama
- `application-dev.yml` - Profil development (H2 Database)
- `application-prod.yml` - Profil production (PostgreSQL)

### 2.1 Fitur Konfigurasi:
- **Database:** H2 untuk development, PostgreSQL untuk production
- **JWT:** Secret key dan expiration time
- **Swagger:** API documentation
- **Logging:** Berbeda level untuk dev dan prod
- **CORS:** Dikonfigurasi untuk frontend integration

---

## LANGKAH 3: DESAIN MODEL/ENTITAS

Telah dibuat 5 entitas utama dengan anotasi JPA dan Lombok:

### 3.1 Project.java
```java
- id (Long): Primary key auto-generated
- title (String): Judul project
- description (TEXT): Deskripsi detail project
- imageUrl (String): URL gambar project
- repoUrl (String): URL repository GitHub
- demoUrl (String): URL demo live
- technologies (List<String>): Teknologi yang digunakan
- isFeatured (Boolean): Apakah project unggulan
- displayOrder (Integer): Urutan tampilan
- createdAt/updatedAt (LocalDateTime): Timestamp
```

### 3.2 Experience.java
```java
- id (Long): Primary key
- title (String): Posisi/jabatan
- company (String): Nama perusahaan
- companyUrl (String): Website perusahaan
- startDate (LocalDate): Tanggal mulai kerja
- endDate (LocalDate): Tanggal selesai kerja (nullable)
- description (TEXT): Deskripsi pekerjaan
- isCurrent (Boolean): Apakah masih bekerja di sini
- displayOrder (Integer): Urutan tampilan
```

### 3.3 Skill.java
```java
- id (Long): Primary key
- name (String): Nama skill
- category (Enum): PROGRAMMING_LANGUAGE, FRAMEWORK, DATABASE, TOOLS, CLOUD, OTHER
- proficiencyLevel (Integer): Level keahlian 1-5
- iconUrl (String): URL icon skill
- displayOrder (Integer): Urutan tampilan
```

### 3.4 ContactMessage.java
```java
- id (Long): Primary key
- name (String): Nama pengirim
- email (String): Email pengirim
- subject (String): Subjek pesan
- message (TEXT): Isi pesan
- isRead (Boolean): Apakah sudah dibaca
- ipAddress (String): IP pengirim
- createdAt (LocalDateTime): Waktu kirim
```

### 3.5 User.java (untuk Authentication)
```java
- id (Long): Primary key
- username (String): Username login
- email (String): Email user
- password (String): Password ter-hash
- role (Enum): ADMIN
- isEnabled (Boolean): Apakah user aktif
- implements UserDetails untuk Spring Security
```

---

## LANGKAH 4: REPOSITORY LAYER

Dibuat repository interfaces yang meng-extend `JpaRepository` dengan custom query methods:

### 4.1 ProjectRepository
- `findByIsFeaturedTrueOrderByDisplayOrderAsc()`: Ambil project unggulan
- `findByKeyword()`: Search berdasarkan title/description
- `findByTechnologiesIn()`: Filter berdasarkan teknologi

### 4.2 ExperienceRepository
- `findByIsCurrentTrueOrderByStartDateDesc()`: Ambil pekerjaan saat ini
- `findAllByOrderByStartDateDesc()`: Urutkan berdasarkan tanggal

### 4.3 SkillRepository
- `findByCategoryOrderByDisplayOrderAsc()`: Filter berdasarkan kategori

### 4.4 ContactMessageRepository
- `findByIsReadFalseOrderByCreatedAtDesc()`: Pesan belum dibaca
- `countByIsReadFalse()`: Hitung pesan belum dibaca

---

## LANGKAH 5: DTO (DATA TRANSFER OBJECTS)

Dibuat DTO untuk memisahkan representasi API dari entitas database:

### 5.1 Request DTOs
- `ProjectRequestDto`: Validasi input project
- `ExperienceRequestDto`: Validasi input experience
- `SkillRequestDto`: Validasi input skill
- `ContactMessageRequestDto`: Validasi input contact
- `LoginRequestDto`: Validasi login

### 5.2 Response DTOs
- `ProjectResponseDto`: Output format project
- `ExperienceResponseDto`: Output format experience
- `SkillResponseDto`: Output format skill
- `ContactMessageResponseDto`: Output format contact message
- `LoginResponseDto`: Output format login (dengan JWT token)
- `ApiResponseDto<T>`: Generic wrapper untuk semua response

### 5.3 Fitur Validation
Menggunakan anotasi Bean Validation:
- `@NotBlank`: Field tidak boleh kosong
- `@Size`: Batasan panjang karakter
- `@Email`: Validasi format email
- `@URL`: Validasi format URL
- `@PastOrPresent`: Tanggal tidak boleh masa depan

---

## LANGKAH 6: EXCEPTION HANDLING

### 6.1 Custom Exceptions
- `ResourceNotFoundException`: Ketika data tidak ditemukan

### 6.2 Global Exception Handler
`@ControllerAdvice` untuk menangani:
- `ResourceNotFoundException` → 404 NOT_FOUND
- `MethodArgumentNotValidException` → 400 BAD_REQUEST dengan detail validasi
- `BadCredentialsException` → 401 UNAUTHORIZED
- `Exception` → 500 INTERNAL_SERVER_ERROR

---

## LANGKAH 7: SECURITY & JWT

### 7.1 JWT Implementation
- `JwtTokenProvider`: Generate dan validate JWT token
- `JwtAuthenticationFilter`: Filter untuk mengecek token di setiap request
- `UserDetailsServiceImpl`: Load user untuk authentication

### 7.2 Security Configuration
- **Public endpoints**: `/api/public/**`, `/api/auth/login`, `/api/contact`
- **Admin endpoints**: `/api/admin/**` (butuh role ADMIN)
- **CORS**: Dikonfigurasi untuk frontend integration
- **JWT**: Stateless session management

---

## LANGKAH 8: IMPLEMENTASI SERVICE LAYER

Service layer telah dibuat dengan logika bisnis lengkap:

### 8.1 ProjectService
- **CRUD Operations**: Create, Read, Update, Delete projects
- **Featured Projects**: Filter project unggulan
- **Search**: Pencarian berdasarkan keyword
- **Technology Filter**: Filter berdasarkan teknologi yang digunakan
- **Mapping**: Konversi antara DTO dan Entity

### 8.2 ExperienceService
- **CRUD Operations**: Manajemen pengalaman kerja
- **Current Experience**: Filter pekerjaan saat ini
- **Timeline**: Urutkan berdasarkan tanggal
- **Validation**: Validasi tanggal dan data

### 8.3 SkillService
- **CRUD Operations**: Manajemen skills
- **Category Filter**: Filter berdasarkan kategori skill
- **Proficiency Level**: Level keahlian 1-5
- **Display Order**: Urutan tampilan

### 8.4 ContactMessageService
- **Message Handling**: Terima dan kelola pesan kontak
- **Read Status**: Mark as read/unread
- **IP Tracking**: Catat IP address pengirim
- **Unread Count**: Hitung pesan belum dibaca

### 8.5 AuthService
- **JWT Authentication**: Login dengan JWT token
- **User Management**: Kelola admin user
- **Password Encryption**: BCrypt password hashing
- **Admin Creation**: Buat user admin baru

---

## LANGKAH 9: IMPLEMENTASI CONTROLLER LAYER

### 9.1 PublicController (`/api/public/**`)
**Endpoint yang dapat diakses tanpa authentication:**

#### Projects
- `GET /api/public/projects` - Semua projects
- `GET /api/public/projects/featured` - Project unggulan
- `GET /api/public/projects/{id}` - Project by ID
- `GET /api/public/projects/search?keyword=...` - Search projects
- `GET /api/public/projects/technologies?technologies=...` - Filter by technology

#### Experiences
- `GET /api/public/experiences` - Semua experiences
- `GET /api/public/experiences/current` - Pekerjaan saat ini
- `GET /api/public/experiences/timeline` - Timeline pengalaman
- `GET /api/public/experiences/{id}` - Experience by ID

#### Skills
- `GET /api/public/skills` - Semua skills
- `GET /api/public/skills/category/{category}` - Skills by category
- `GET /api/public/skills/{id}` - Skill by ID

#### Contact
- `POST /api/public/contact` - Kirim pesan kontak

### 9.2 AdminController (`/api/admin/**`)
**Endpoint yang memerlukan JWT authentication dan role ADMIN:**

#### Project Management
- `POST /api/admin/projects` - Create project
- `PUT /api/admin/projects/{id}` - Update project
- `DELETE /api/admin/projects/{id}` - Delete project

#### Experience Management
- `POST /api/admin/experiences` - Create experience
- `PUT /api/admin/experiences/{id}` - Update experience
- `DELETE /api/admin/experiences/{id}` - Delete experience

#### Skill Management
- `POST /api/admin/skills` - Create skill
- `PUT /api/admin/skills/{id}` - Update skill
- `DELETE /api/admin/skills/{id}` - Delete skill

#### Message Management
- `GET /api/admin/messages` - All messages
- `GET /api/admin/messages/unread` - Unread messages
- `GET /api/admin/messages/{id}` - Message by ID
- `PUT /api/admin/messages/{id}/read` - Mark as read
- `PUT /api/admin/messages/{id}/unread` - Mark as unread
- `DELETE /api/admin/messages/{id}` - Delete message
- `GET /api/admin/messages/unread/count` - Unread count

### 9.3 AuthController (`/api/auth/**`)
- `POST /api/auth/login` - Login dan dapatkan JWT token

---

## LANGKAH 10: CARA MENJALANKAN APLIKASI

### 10.1 Persiapan Environment

1. **Install Java 17+**
2. **Install Maven 3.6+**
3. **Install PostgreSQL** (untuk production)

### 10.2 Menjalankan dalam Mode Development

```bash
# Clone atau download project
cd portfolio-api

# Install dependencies
mvn clean install

# Jalankan aplikasi (akan menggunakan H2 database)
mvn spring-boot:run

# Atau dengan profile development explicit
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### 10.3 Akses Aplikasi

- **API Base URL**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **H2 Console**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:testdb`
  - Username: `sa`
  - Password: `password`

### 10.4 Default Admin User

Aplikasi akan otomatis membuat admin user default:
- **Username**: admin
- **Password**: admin123
- **Email**: admin@portfolio.com

**⚠️ PENTING**: Ganti password default setelah login pertama!

### 10.5 Cara Login dan Mendapatkan Token

```bash
# Login request
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'

# Response akan berisi JWT token
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "type": "Bearer",
    "username": "admin",
    "email": "admin@portfolio.com"
  }
}
```

### 10.6 Menggunakan JWT Token

```bash
# Gunakan token untuk mengakses admin endpoints
curl -X GET http://localhost:8080/api/admin/messages \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..."
```

---

## LANGKAH 11: SETUP UNTUK PRODUCTION

### 11.1 Database PostgreSQL

```sql
-- Buat database dan user
CREATE DATABASE portfolio_db;
CREATE USER portfolio_user WITH PASSWORD 'portfolio_password';
GRANT ALL PRIVILEGES ON DATABASE portfolio_db TO portfolio_user;
```

### 11.2 Environment Variables

```bash
# Set environment variables
export DB_USERNAME=portfolio_user
export DB_PASSWORD=portfolio_password
export JWT_SECRET=your-very-long-and-secure-secret-key
export JWT_EXPIRATION=86400000
export PORT=8080
```

### 11.3 Build dan Run Production

```bash
# Build JAR file
mvn clean package -DskipTests

# Run dengan profile production
java -jar target/portfolio-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

### 11.4 Docker Support (Opsional)

```dockerfile
FROM openjdk:17-jdk-slim

WORKDIR /app

COPY target/portfolio-api-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
```

---

## LANGKAH 12: TESTING API

### 12.1 Test Public Endpoints

```bash
# Get all projects
curl http://localhost:8080/api/public/projects

# Get featured projects
curl http://localhost:8080/api/public/projects/featured

# Send contact message
curl -X POST http://localhost:8080/api/public/contact \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "subject": "Test Message",
    "message": "This is a test message"
  }'
```

### 12.2 Test Admin Endpoints

```bash
# Create new project (requires token)
curl -X POST http://localhost:8080/api/admin/projects \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "My Portfolio Website",
    "description": "A responsive portfolio website built with React",
    "imageUrl": "https://example.com/image.jpg",
    "repoUrl": "https://github.com/username/portfolio",
    "demoUrl": "https://portfolio.example.com",
    "technologies": ["React", "TypeScript", "Tailwind CSS"],
    "isFeatured": true,
    "displayOrder": 1
  }'
```

---

## LANGKAH 13: MONITORING & MAINTENANCE

### 13.1 Actuator Endpoints

- **Health Check**: http://localhost:8080/actuator/health
- **Application Info**: http://localhost:8080/actuator/info
- **Metrics**: http://localhost:8080/actuator/metrics

### 13.2 Logging

Aplikasi menggunakan logback untuk logging:
- **Development**: DEBUG level ke console
- **Production**: INFO level ke file

### 13.3 Security Best Practices

1. **Ganti JWT secret** untuk production
2. **Gunakan HTTPS** di production
3. **Set strong password** untuk admin user
4. **Monitor logs** untuk aktivitas mencurigakan
5. **Backup database** secara regular

---

## RINGKASAN FITUR

✅ **RESTful API** dengan Spring Boot 3  
✅ **JWT Authentication** untuk admin endpoints  
✅ **Database Support** H2 (dev) dan PostgreSQL (prod)  
✅ **Input Validation** dengan Bean Validation  
✅ **Exception Handling** yang comprehensive  
✅ **API Documentation** dengan Swagger/OpenAPI  
✅ **CORS Support** untuk frontend integration  
✅ **Security Configuration** dengan Spring Security  
✅ **Logging** dengan berbagai level  
✅ **Health Checks** dengan Actuator  

Aplikasi Portfolio API Backend ini siap digunakan sebagai CMS backend untuk website portofolio dengan fitur lengkap untuk mengelola projects, experiences, skills, dan contact messages!
