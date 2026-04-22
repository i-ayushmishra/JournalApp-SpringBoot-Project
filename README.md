
# 📝 Journal Application – Spring Boot Backend Project 

A backend application built using Spring Boot and MongoDB that allows users to create and manage journal entries securely.
The project focuses on real-world backend practices such as authentication, structured architecture, and external integrations.

---

## 🚀 Tech Stack

* Java
* Spring Boot
* Spring Security (JWT + OAuth2)
* MongoDB
* Maven
* Java Mail Sender
* JUnit

---

## ✨ Features

* Secure user authentication using JWT
* Google OAuth2 login integration
* Create, read, update, and delete journal entries
* Email notification service
* Sentiment analysis support for entries
* Scheduled background tasks
* Clean layered architecture (Controller → Service → Repository)
* Unit and integration testing

---

## 📂 Project Structure

```bash
src/main/java/com/ayush/journalApp/
├── config
├── controller
├── entity
├── enums
├── filter
├── repository
├── scheduler
├── service
├── utilis
```

---

## 🛠️ API Overview

| Method | Endpoint      | Description     |
| ------ | ------------- | --------------- |
| POST   | /journal      | Create entry    |
| GET    | /journal      | Get all entries |
| PUT    | /journal/{id} | Update entry    |
| DELETE | /journal/{id} | Delete entry    |

---

## ⚙️ Configuration

Sensitive data is not stored in the repository.
Environment variables are used for configuration:

* `MONGO_URI`
* `MAIL_USERNAME`
* `MAIL_PASSWORD`
* `GOOGLE_CLIENT_ID`
* `GOOGLE_CLIENT_SECRET`

---

## ▶️ Running the Project

```bash
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```

---

## 🧪 Running Tests

```bash
./mvnw test
```

---

## 🔐 Security

* JWT-based stateless authentication
* OAuth2 login support
* Environment-based secret management

---

## 📌 Future Improvements

* Frontend integration
* Docker support
* CI/CD pipeline
* Role-based access control

---

## 👨‍💻 Author

Ayush Mishra

Email:- ayushmishra.workmail@gmail.com

---

## 📎 Note

This project was built to strengthen backend development skills by implementing real-world features like authentication, third-party login, and background processing.
The focus was on writing clean, maintainable code and following a structured approach to application design.

