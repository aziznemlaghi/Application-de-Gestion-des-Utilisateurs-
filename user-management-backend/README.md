# User Management Backend - Spring Boot

Application Spring Boot pour la gestion des utilisateurs avec Spring Security et JWT.

## 🚀 Technologies

- Java 17
- Spring Boot 3.1.5
- Spring Security
- Spring Data JPA
- PostgreSQL
- Lombok
- MapStruct
- JWT (jjwt)
- Maven

## 📋 Prérequis

- JDK 17 ou supérieur
- Maven 3.6+
- PostgreSQL 12+

## ⚙️ Installation

### 1. Cloner/Extraire le projet

```bash
cd user-management-backend
```

### 2. Configurer PostgreSQL

Créer une base de données PostgreSQL :

```sql
CREATE DATABASE userdb;
```

### 3. Configuration

Modifier `src/main/resources/application.yml` si nécessaire :

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/userdb
    username: postgres
    password: password  # Changez ceci
```

### 4. Compiler le projet

```bash
mvn clean install
```

### 5. Lancer l'application

```bash
mvn spring-boot:run
```

L'application démarre sur : **http://localhost:8080**

## 🔑 Utilisateur par défaut

Au premier démarrage, un utilisateur admin est créé automatiquement :

- **Login**: `admin`
- **Password**: `admin123`
- **Email**: admin@example.com

## 📝 Endpoints API

### Authentication
- `POST /api/auth/login` - Connexion (retourne un token JWT)

### Users (protégés par JWT)
- `GET /api/users` - Liste tous les utilisateurs
- `GET /api/users/{id}` - Récupérer un utilisateur par ID
- `POST /api/users` - Créer un utilisateur
- `PUT /api/users/{id}` - Mettre à jour un utilisateur
- `DELETE /api/users/{id}` - Supprimer un utilisateur
- `PATCH /api/users/{id}/activate` - Activer un utilisateur
- `PATCH /api/users/{id}/deactivate` - Désactiver un utilisateur
- `GET /api/users/stats` - Statistiques des utilisateurs

## 📦 Structure du projet

```
src/main/java/com/app/projet2/
├── config/                      # Configuration (Security, JWT)
│   ├── SecurityConfig.java
│   ├── JwtUtil.java
│   ├── JwtAuthenticationFilter.java
│   └── DataInitializer.java
├── controller/                  # Controllers REST
│   ├── AuthController.java
│   └── UserController.java
├── dto/                         # Data Transfer Objects
│   ├── UserRequestDTO.java
│   ├── UserResponseDTO.java
│   ├── LoginRequestDTO.java
│   └── LoginResponseDTO.java
├── entity/                      # Entités JPA
│   └── User.java
├── exception/                   # Gestion des exceptions
│   ├── ResourceNotFoundException.java
│   ├── DuplicateResourceException.java
│   └── GlobalExceptionHandler.java
├── mapper/                      # MapStruct mappers
│   └── UserMapper.java
├── repository/                  # Repositories JPA
│   └── UserRepository.java
├── service/                     # Services métier
│   ├── UserService.java
│   └── CustomUserDetailsService.java
└── UserManagementApplication.java
```

## 🔒 Sécurité

- Authentification JWT
- Mots de passe cryptés avec BCrypt
- CORS configuré pour http://localhost:4200
- Validation des données d'entrée
- Gestion globale des exceptions

## 🧪 Tests

```bash
mvn test
```

## 📦 Build Production

```bash
mvn clean package
java -jar target/projet2-1.0.0.jar
```

## 🛠️ Dépannage

### Erreur de connexion à PostgreSQL
Vérifiez que PostgreSQL est démarré et que les credentials sont corrects dans `application.yml`

### Port déjà utilisé
Changez le port dans `application.yml`:
```yaml
server:
  port: 8081
```

### Erreur MapStruct
Assurez-vous que les annotation processors sont configurés dans votre IDE

## 💡 Fonctionnalités

✅ CRUD complet des utilisateurs
✅ Authentification JWT
✅ Gestion des rôles (extensible)
✅ Validation des données
✅ Gestion des erreurs
✅ CORS configuré
✅ Données initiales (admin par défaut)
✅ Activation/Désactivation des utilisateurs
✅ Statistiques des utilisateurs
✅ Recherche d'utilisateurs

## 📚 Documentation

- Spring Boot: https://spring.io/projects/spring-boot
- Spring Security: https://spring.io/projects/spring-security
- JWT: https://jwt.io/
- MapStruct: https://mapstruct.org/
- Lombok: https://projectlombok.org/

## 🔗 Frontend

Ce backend est conçu pour fonctionner avec le frontend Angular fourni séparément.

