#  RestAssured API Testing Project

## Overview
This project demonstrates **API testing using RestAssured**, **TestNG**, and **Maven** in Java.  
It covers the complete **CRUD operations** (Create, Read, Update, Delete) for the `/user` endpoint of the **Swagger Petstore API**.

The goal is to practice REST API testing with assertions, JSON handling, and proper project structure.

---

## Project Structure
restassured-api-testing/
 ├── pom.xml                  # Maven dependencies and project config
 ├── testng.xml               # TestNG suite configuration
 └── src/
     └── test/
         └── java/
             ├── base/
             │    └── BaseTest.java
             ├── tests/
             │    └── UserCRUDTest.java
             └── utils/
                  └── PayloadUtil.java

---

##  Tools & Technologies
- **Java (JDK 8 or higher)**
- **RestAssured**
- **TestNG**
- **Maven**
- **IntelliJ IDEA / Eclipse**
- **Swagger Petstore API** (https://petstore.swagger.io/)

---

## How to Run the Tests
1. Clone the repository:
   ```bash
   git clone https://github.com/Riteshpatil919/restassured-api-testing.git
