# Complaint Registration Portal – Backend

This repository contains the **backend application** for the Complaint Registration Portal.  
It handles complaint registration, status tracking, and administrative operations through RESTful APIs.

The backend is developed using **Java and Spring Boot** and was built and run using **Eclipse IDE**.

---

## Features

- Register and manage complaints  
- Track complaint status and resolution time  
- Role-based operations (User / Admin)  
- RESTful API architecture  
- Clean layered design (Controller, Service, Repository)

---

## Tech Stack

- Java  
- Spring Boot  
- Spring Web  
- Spring Data JPA  
- MySQL / PostgreSQL Database  
- Maven  
- Eclipse IDE  

---

## Running the Project in Eclipse

1. Clone the repository
   ```bash
   git clone <backend-repo-url>
2. Open Eclipse
  File → Import → Existing Maven Project
  Select the project directory
3. Update Maven dependencies
  Right-click project → Maven → Update Project
4.Run the application
  Right-click main class → Run As → Spring Boot App

Backend runs at:
http://localhost:9090

Frontend Integration

This backend exposes REST APIs consumed by the React frontend.
Make sure the frontend application is running to test end-to-end functionality.

Author
Nikhath
Full Stack Developer
