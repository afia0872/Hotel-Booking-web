# 🏨 Hotel Booking Web Application

![Hotel Booking App Screenshot](C:\Users\Hp\Desktop\springboot\src\main\resources\static\images\Screenshot (305).png)


A Spring Boot–based full-stack hotel reservation system designed for real-time booking, user management, and a smooth hotel search experience.

This project demonstrates a clean backend architecture, practical REST API design, and hands-on use of Spring Boot features such as Spring MVC, Spring Data JPA (Hibernate), exception handling, layered architecture, security, and MySQL integration. It is built with a focus on **scalability**, **maintainability**, and **industry-standard coding practices** — great to discuss in interviews or show to recruiters.

---

## 🚀 Features

### ✅ User Features
- Register and log in as a customer  
- Search hotels by city, date, and room type  
- View hotel details, available rooms, and pricing  
- Book a room instantly  
- View booking history  
- Secure CRUD operations for user-side actions

### 🏨 Admin Features
- Add, update, or delete hotels  
- Manage rooms and pricing  
- View all bookings and customer details  
- Admin dashboard for basic hotel statistics

---

## 🛠️ Tech Stack

**Backend**
- Java 8+  
- Spring Boot (Spring MVC, Spring Data JPA)  
- RESTful APIs  
- MySQL  
- Maven

**Frontend (if included)**
- React / HTML / CSS / JavaScript  
*(Update this line with the actual frontend tech you used.)*

---

## 📡 Sample API Endpoints

**Hotels**
- `POST /hotels` — Add hotel  
- `GET /hotels` — Get all hotels  
- `GET /hotels/{id}` — Get hotel by ID

**Booking**
- `POST /book` — Book a room  
- `GET /bookings/{userId}` — Get bookings for a user

*(I can add full endpoint documentation if you share your controller files.)*

---

## 🗄️ Database Structure (Sample)
**Tables**
- `hotel`, `room`, `booking`, `user`

**Relationships**
- One Hotel → Many Rooms  
- One User → Many Bookings  
- One Room → Many Bookings

---

## 📥 How to Run the Project (Local)

1. Clone the project:
```bash
git clone https://github.com/your-username/hotel-booking.git
cd hotel-booking
# 2. Optional: set your git user if not set previously
git config user.name "Your Name"
git config user.email "your-email@example.com"

# 3. Stage, commit and push
git add README.md
git commit -m "Add project README"
# If first push or branch not tracked, run one of these:
git push -u origin main
# or if your branch is master:
# git push -u origin master

# If you already have a tracked branch, just:
# git push


