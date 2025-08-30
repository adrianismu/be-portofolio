# Portfolio API - Quick Test Commands

## 1. Login and Get Token
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'
```

## 2. Test Public Endpoints

### Get All Projects
```bash
curl http://localhost:8080/api/public/projects
```

### Get All Skills
```bash
curl http://localhost:8080/api/public/skills
```

### Send Contact Message
```bash
curl -X POST http://localhost:8080/api/public/contact \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "subject": "Test Message",
    "message": "This is a test message from API testing"
  }'
```

## 3. Test Admin Endpoints (Replace YOUR_JWT_TOKEN)

### Create Project
```bash
curl -X POST http://localhost:8080/api/admin/projects \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Portfolio Website",
    "description": "A modern portfolio website built with React and Spring Boot",
    "imageUrl": "https://via.placeholder.com/400x300",
    "repoUrl": "https://github.com/username/portfolio",
    "demoUrl": "https://portfolio.example.com",
    "technologies": ["React", "TypeScript", "Spring Boot", "PostgreSQL"],
    "isFeatured": true,
    "displayOrder": 1
  }'
```

### Create Experience
```bash
curl -X POST http://localhost:8080/api/admin/experiences \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Software Developer",
    "company": "Tech Company",
    "companyUrl": "https://techcompany.com",
    "startDate": "2023-01-01",
    "endDate": null,
    "description": "Developing web applications using Java and React",
    "isCurrent": true,
    "displayOrder": 1
  }'
```

### Create Skill
```bash
curl -X POST http://localhost:8080/api/admin/skills \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Java",
    "category": "PROGRAMMING_LANGUAGE",
    "proficiencyLevel": 5,
    "iconUrl": "https://cdn.jsdelivr.net/gh/devicons/devicon/icons/java/java-original.svg",
    "displayOrder": 1
  }'
```

### Get Contact Messages
```bash
curl -X GET http://localhost:8080/api/admin/messages \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## 4. Filter and Search Examples

### Search Projects
```bash
curl "http://localhost:8080/api/public/projects/search?keyword=portfolio"
```

### Filter Projects by Technology
```bash
curl "http://localhost:8080/api/public/projects/technologies?technologies=React,TypeScript"
```

### Get Skills by Category
```bash
curl http://localhost:8080/api/public/skills/category/PROGRAMMING_LANGUAGE
```

## 5. Health Check
```bash
curl http://localhost:8080/actuator/health
```

## 6. API Documentation
Open in browser: http://localhost:8080/swagger-ui.html
