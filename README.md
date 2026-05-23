# 🛒 Java E-Commerce Platform

A professional, full-stack e-commerce web application built using **Java Servlet**, **JSP**, and **MySQL**. This project demonstrates strong backend web development fundamentals, focusing on MVC architecture, robust session handling, and secure database integration.

## 📖 Overview

This platform provides a complete shopping experience, including user authentication, product browsing, dynamic shopping cart management, and order processing. The project was designed and refined to showcase practical Java web development skills, emphasizing clean architecture, code readability, and reliable data handling without over-relying on heavy frameworks.

## 🚀 Key Features

### 👤 User Experience
* **Secure Authentication:** User registration and login with input validation.
* **Session Management:** Reliable session-based state management across pages.
* **Product Catalog:** Dynamic product browsing and detailed product pages.
* **Shopping Cart:** Add/remove items, safely update quantities, and process checkouts.

### 🧑‍💼 Admin Capabilities
* **Product & Category Management:** Create, update, and organize product listings.
* **Order Tracking:** Monitor and manage customer orders.
* **Customer Management:** Oversee user accounts and access.

## 🛠️ Tech Stack

* **Backend:** Java Servlet, JSP (JavaServer Pages), JDBC
* **Frontend:** HTML5, CSS3, JavaScript, Bootstrap
* **Database:** MySQL
* **Server:** Apache Tomcat (Version 9+)
* **Build/IDE:** Standard Java Web Project structure (Eclipse/IntelliJ compatible)

## 📂 Project Structure

```bash
ecommerce-platform/
├── src/main/java/       # Backend logic (Controllers, Models, DAOs, Config)
├── src/main/webapp/     # Frontend resources (JSP pages, CSS, JS, Images)
├── WebShop-sql/         # Database initialization scripts
└── README.md
```

## ⚙️ Setup Instructions

### Prerequisites
* Java JDK 8 or higher
* Apache Tomcat 9 or higher
* MySQL Server
* Java IDE (IntelliJ IDEA, Eclipse, or NetBeans)

### Option 1: Run Locally Using an IDE
1. **Clone the repository:**
   ```bash
   git clone https://github.com/hoainamdang10/ecommerce-platform.git
   cd ecommerce-platform
   ```
2. **Import the project:** Open your preferred Java IDE and import the repository as a Java Web Project.
3. **Database Setup:** 
   - Open MySQL and run the SQL scripts found in the `WebShop-sql/` directory to create the schema and initial data.
   - Update your database credentials (username/password) in `src/main/java/config/ConnectionSQL.java`.
4. **Configure Tomcat:** Add your local Apache Tomcat server to your IDE and deploy the project artifact.
5. **Run:** Start the server and navigate to `http://localhost:8080/` (or your configured context path).

### Option 2: Deploy WAR File on Apache Tomcat
1. **Build the WAR:** Use your IDE or build tool to generate a `.war` file for the project.
2. **Deploy:** Copy the generated `.war` file into your Tomcat's `webapps/` directory (`<TOMCAT_HOME>/webapps/`).
3. **Start Tomcat:** Run `bin/startup.sh` (Mac/Linux) or `bin/startup.bat` (Windows).
4. **Access the App:** Open your browser and go to `http://localhost:8080/ecommerce-platform`.

## 🙋 My Contributions

In refactoring and improving this project, my key contributions include:
* **Enhanced Security & Validation:** Implemented robust backend validation for authentication (Login/Register) and shopping cart logic to prevent invalid states and server errors.
* **Code Quality Improvements:** Refactored naming conventions, removed unused imports, and formatted Java code for professional readability.
* **Database Reliability:** Improved JDBC connection handling and added clear documentation for credential configuration without altering the core database schema.
* **UI/UX Polish:** Standardized JSP pages and updated visible Vietnamese UI text to professional English for broader accessibility.
* **Documentation:** Completely rewrote the project documentation to clearly communicate the technical architecture and setup process to recruiters and collaborators.

## 📌 Future Improvements

* Integrate a modern framework like Spring Boot for the backend.
* Add RESTful API endpoints for mobile client support.
* Enhance responsive design for a better mobile experience.
* Implement a real online payment gateway integration (e.g., Stripe/PayPal).
* Containerize the application using Docker for easier setup.
