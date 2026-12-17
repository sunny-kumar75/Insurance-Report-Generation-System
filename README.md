# Insurance Report Generation System

## Project Overview
The Insurance Report Generation System is a web-based application developed using Java and Spring Boot. It helps manage citizen insurance plan records, search records using different criteria, and generate reports in PDF and Excel formats.

The system also supports sending generated PDF reports through email as attachments.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- JSP
- Bootstrap
- Apache POI (Excel generation)
- OpenPDF (PDF generation)
- JavaMailSender (Email integration)
- Maven

## Features
- Search insurance records by plan name, plan status, gender, and date range.
- Display citizen insurance plan details.
- Export records into Excel format.
- Generate PDF reports.
- Send PDF reports through email as attachments.
- Store and manage records using MySQL.

## Project Structure
```text
src/main/java/com/jrtp/
├── controller/
├── entity/
├── repo/
├── request/
├── service/
└── utils/

src/main/webapp/
└── WEB-INF/
    └── views/
```

## Database Configuration
Create a MySQL database named `jrtp`.

Configure your database and email credentials using environment variables in `application.properties`.

## How to Run the Project

1. Clone the repository:
   ```bash
   git clone https://github.com/sunny-kumar75/Insurance-Report-Generation-System.git
   ```

2. Open the project in IntelliJ IDEA.

3. Configure MySQL database credentials.

4. Set the required email environment variables.

5. Run the Spring Boot application.

6. Open:
   ```text
   http://localhost:8080/
   ```

## Author
Sunny Kumar
