# RFID-Based Security System

A web-based RFID security management system built with Spring Boot that enables secure access control through RFID card authentication.

## Features

- **User Management**: Register and manage users with role-based access (ADMIN/USER)
- **RFID Card Management**: Associate RFID cards with users for access control
- **Access Control**: Verify RFID card access in real-time
- **Access Logging**: Track and monitor all access attempts with timestamps
- **Admin Dashboard**: Comprehensive admin panel for user and card management
- **Secure Authentication**: Spring Security integration with encrypted passwords

## Tech Stack

- **Backend**: Spring Boot 3.2.5
- **Database**: H2 (in-memory) / MySQL
- **Security**: Spring Security
- **Template Engine**: Thymeleaf
- **Build Tool**: Maven
- **Java Version**: 17

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL (optional, H2 is configured by default)

## Installation

1. Clone the repository:
```bash
git clone https://github.com/Neemasree/Rfid-Based-Security-system.git
cd Rfid-Based-Security-system
```

2. Navigate to the project directory:
```bash
cd demo
```

3. Build the project:
```bash
mvn clean install
```

4. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Configuration

### Database Configuration

The application uses H2 in-memory database by default. To use MySQL, update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/rfiddb
spring.datasource.username=<your-username>
spring.datasource.password=<your-password>
spring.jpa.hibernate.ddl-auto=update
```

## Usage

### Default Credentials

The system initializes with default admin credentials (configured in DataInitializer):
- Check the DataInitializer.java file for default credentials

### User Roles

- **ADMIN**: Full access to user management, card management, and access logs
- **USER**: Limited access to personal profile and card information

### Main Endpoints

- `/` - Home page
- `/login` - User login
- `/register` - New user registration
- `/admin/users` - User management (Admin only)
- `/admin/add-card` - Add RFID cards (Admin only)
- `/access/check` - Check RFID card access
- `/access/logs` - View access logs (Admin only)

## Project Structure

```
demo/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── config/          # Security and initialization configs
│   │   │   ├── controller/      # REST and web controllers
│   │   │   ├── model/           # Entity classes
│   │   │   ├── repository/      # JPA repositories
│   │   │   ├── service/         # Business logic
│   │   │   └── RfidSecurityApplication.java
│   │   └── resources/
│   │       ├── static/          # CSS and JS files
│   │       ├── templates/       # Thymeleaf templates
│   │       └── application.properties
│   └── test/                    # Unit tests
├── pom.xml
└── mvnw
```

## API Endpoints

### Access Control
- `POST /access/verify` - Verify RFID card access
- `GET /access/logs` - Retrieve access logs

### Admin Operations
- `GET /admin/users` - List all users
- `POST /admin/users` - Create new user
- `PUT /admin/users/{id}` - Update user
- `DELETE /admin/users/{id}` - Delete user
- `POST /admin/cards` - Add RFID card

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is open source and available under the MIT License.

## Contact

Neemasree - [GitHub](https://github.com/Neemasree)

Project Link: [https://github.com/Neemasree/Rfid-Based-Security-system](https://github.com/Neemasree/Rfid-Based-Security-system)
