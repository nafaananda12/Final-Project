# LMS B2B Automation Testing

Automation testing project for the LMS B2B application using **Selenium WebDriver**, **Cucumber**, **TestNG**, **Rest Assured**, and **GraphQL**.

## 📌 Overview

This project contains automated testing for both UI and API of the LMS B2B application.

### UI Automation
- Login
- Media Library
- Employee Management

### API Automation
- REST API Testing
- GraphQL API Testing
- Authentication
- Employee
- Media Library

---

## 🛠 Tech Stack

- Java 17
- Selenium WebDriver
- Cucumber
- TestNG
- Rest Assured
- Maven / Gradle
- IntelliJ IDEA

---

## 📂 Project Structure

```
src
├── main
│   └── java
│       ├── api
│       └── ui
│
└── test
    ├── java
    │   ├── api
    │   │   ├── graphql
    │   │   └── rest
    │   └── ui
    │       ├── runners
    │       ├── pages
    │       └── stepdefs
    │
    └── resources
        ├── features
        ├── config
        └── testng.xml
```

---

## ⚙️ Prerequisites

Before running this project, ensure you have installed:

- Java 17+
- IntelliJ IDEA
- Git
- Google Chrome
- Gradle (or use Gradle Wrapper)

---

## 🚀 Installation

Clone repository

```bash
git clone https://github.com/nafaananda12/Final-Project.git
```

Go to project

```bash
cd Final-Project
```

Install dependencies

```bash
./gradlew build
```

---

## ▶️ Running Test

### Run all tests

```bash
./gradlew test
```

### Run TestNG Suite

```bash
./gradlew test -Dsuite=testng.xml
```

### Run specific Cucumber Runner

Run the desired runner class from IntelliJ IDEA or TestNG.

---

## 📋 Test Coverage

### UI Automation

- Login
    - Successful Login
    - Invalid Password
    - Unregistered Email
    - Empty Email
    - Empty Password
- Media Library
    - Open Add Media Modal
    - Upload Media
    - Validation
    - Edit Media
    - Delete Media

### API Automation

#### GraphQL

- Authentication
- Employee
- Media Library

#### REST API

- Authentication
- CRUD API
- Response Validation
- Status Code Validation

---

## 📊 Test Reports

Reports are generated automatically after execution.

Example locations:

```
build/reports/tests/test/index.html
```

or

```
test-output/index.html
```

---

## 👤 Author

**Nafa Ananda**

GitHub:
https://github.com/nafaananda12

---

## 📄 License

This project is created for learning and portfolio purposes.
