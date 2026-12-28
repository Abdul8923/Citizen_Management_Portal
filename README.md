# 🏛️ Citizen Management Portal

### Smart Citizen Benefit Management & Reporting System

A web-based application developed using **Java, Spring Boot, JSP, and MySQL** to manage citizen benefit records, perform dynamic searches, generate PDF and Excel reports, and send reports through email or download them directly.

---

## 🚀 Features

- 🔍 **Dynamic Search** – Search citizen records using multiple criteria.
- 📋 **Dynamic Dropdowns** – Load Plan Names and Plan Statuses dynamically from MySQL.
- 👥 **Citizen Records** – View citizen benefit and registration details.
- ⚡ **Dynamic Query (QBE)** – Search records using Spring Data JPA Query by Example.
- 📄 **PDF Generation** – Generate PDF reports containing filtered citizen records.
- 📊 **Excel Generation** – Export citizen records into Excel spreadsheets.
- 📧 **Email PDF Reports** – Send generated PDF reports as email attachments.
- 📧 **Email Excel Reports** – Send generated Excel reports as email attachments.
- ⬇️ **Download PDF** – Download generated PDF reports directly.
- ⬇️ **Download Excel** – Download generated Excel reports directly.
- 🎨 **Responsive UI** – User-friendly interface using JSP and Bootstrap.

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend Development |
| Spring Boot | Application Framework |
| Spring MVC | Request Handling |
| Spring Data JPA | Database Operations |
| Hibernate | ORM |
| MySQL | Database |
| JSP & JSTL | View Layer |
| Bootstrap | UI Design |
| iText PDF | PDF Generation |
| Apache POI | Excel Generation |
| Spring Boot Mail | Email Integration |
| Maven | Dependency Management |

---

## 🏗️ Project Architecture

```text
Citizen-Management-Portal
│
├── src/main/java
│   └── in.ashokit
│       │
│       ├── controller
│       │   └── ReportController.java
│       │
│       ├── service
│       │   ├── ReportService.java
│       │   ├── ReportServiceImpl.java
│       │   └── EmailService.java
│       │
│       ├── repository
│       │   └── CitizenRepository.java
│       │
│       ├── entity
│       │   └── CitizenEntity.java
│       │
│       ├── binding
│       │   └── SearchRequest.java
│       │
│       ├── utils
│       │   ├── PdfGenerator.java
│       │   └── ExcelGenerator.java
│       │
│       └── runner
│           └── DataLoader.java
│
├── src/main/resources
│   └── application.yml
│
├── src/main/webapp
│   └── views
│       └── index.jsp
│
└── pom.xml
```

---

## 🔍 Dynamic Search Functionality

The application supports searching citizen records using:

- Plan Name
- Plan Status
- Gender
- Start Date
- End Date

### Implementation: Spring Data JPA Query by Example

```java
ExampleMatcher matcher = ExampleMatcher.matching()
        .withIgnoreNullValues()
        .withIgnoreCase()
        .withStringMatcher(
                ExampleMatcher.StringMatcher.EXACT
        );

Example<CitizenEntity> example =
        Example.of(entity, matcher);

return repository.findAll(example);
```

The search dynamically applies the supplied criteria without requiring multiple hardcoded queries.

---

## 📄 Report Generation

The application generates reports using the filtered citizen records.

| Feature | PDF | Excel |
|---|---|---|
| Generate Report | ✅ | ✅ |
| Email Attachment | ✅ | ✅ |
| Direct Download | ✅ | ✅ |
| Filtered Records | ✅ | ✅ |

### Report Workflow

```text
User Searches Citizen Records
             |
             v
     Filtered Results
             |
             v
      Select Report Type
             |
       +-----+-----+
       |           |
       v           v
      PDF         Excel
       |           |
       v           v
 PdfGenerator  ExcelGenerator
       |           |
       +-----+-----+
             |
       +-----+-----+
       |           |
       v           v
     Download    Email
```

---

## 📧 Email Integration

Integrated Gmail SMTP using Spring Boot Mail.

Users can enter a recipient email address and send generated reports as attachments.

**Email Message:**

```text
Subject: Citizen Report PDF

Please find the citizen report attached.
```

Supported attachments:

- CitizenReport.pdf
- CitizenReport.xlsx

---

## ⬇️ Download Functionality

Users can download reports directly without entering an email address.

**Available download endpoints:**

| Method | Endpoint | Description |
|---|---|---|
| POST | `/download-pdf` | Download PDF report |
| POST | `/download-excel` | Download Excel report |

Reports are generated in memory and returned as downloadable files.

---

## ⚙️ Installation & Setup

### 1. Clone Repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

### 2. Configure MySQL

```sql
CREATE DATABASE mini_1;
```

Configure `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3307/mini_1
    username: root
    password: YOUR_DB_PASSWORD

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

### 3. Configure Gmail SMTP

Set environment variables:

```text
MAIL_USERNAME=your-email@gmail.com
MAIL_APP_PASSWORD=your-google-app-password
```

Configure `application.yml`:

```yaml
spring:
  mail:
    host: smtp.gmail.com
    port: 587
    username: ${MAIL_USERNAME}
    password: ${MAIL_APP_PASSWORD}
    properties:
      mail:
        smtp:
          auth: true
          starttls:
            enable: true
```

**Security:** Never commit your Gmail App Password or database credentials to GitHub.

### 4. Run Application

```bash
mvn clean install
mvn spring-boot:run
```

### 5. Open Application

```text
http://localhost:8080/
```

---

## 📌 Key Modules

| Module | Responsibility |
|---|---|
| ReportController | Handles search, email and download requests |
| ReportServiceImpl | Contains business logic |
| CitizenRepository | Database interaction |
| CitizenEntity | Citizen data representation |
| SearchRequest | Search criteria binding |
| PdfGenerator | PDF report generation |
| ExcelGenerator | Excel report generation |
| EmailService | Sends email attachments |
| DataLoader | Loads initial sample records |

---

## 🎯 Learning Outcomes

This project demonstrates practical implementation of:

- Spring Boot MVC architecture.
- Constructor-based dependency injection.
- Spring Data JPA and Hibernate.
- Dynamic searching using Query by Example.
- JSP and JSTL integration.
- MySQL database integration.
- PDF and Excel generation.
- Gmail SMTP integration.
- Sending email attachments.
- File download using Spring MVC ResponseEntity.
- Maven dependency management.

---

## 👨‍💻 Author

**Sheikh Abdul Jabbar**

Java Backend Developer

**Technologies:** Java | Spring Boot | Spring MVC | Spring Data JPA | Hibernate | MySQL

---

⭐ If you find this project useful, consider giving it a star!
