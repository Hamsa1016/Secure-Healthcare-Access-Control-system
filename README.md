# Secure Healthcare Access control System with Time , Location based Access and Session token expiry

A secure healthcare management backend system built using Spring Boot, implementing Role-Based Access Control (RBAC), JWT Authentication, Shift-Based Access Control, and Rule Engine Security for hospital staff such as Doctors, Nurses, Receptionists, and Admins.

---

# 🚀 Features

## 🔐 Authentication & Authorization

- JWT Token Authentication
- Secure Login System
- BCrypt Password Encryption
- Spring Security Integration
- Role-Based Access Control (RBAC)

---

# 👨‍⚕️ Roles Supported

- ADMIN
- DOCTOR
- HEAD_NURSE
- DEPT_NURSE
- RECEPTIONIST

---

# 🏗️ System Architecture

Frontend → REST APIs → Spring Boot Backend → MySQL Database

### Security Flow

JWT Authentication → Role Validation → Shift Validation → Rule Engine Validation

---

# 🛡️ Security Features

## ✅ Shift-Based Access Control

Users can access dashboards only during their assigned shift timings.

### Supported Shifts

- Morning Shift 🌅
- Evening Shift 🌆
- Night Shift 🌙

---

## 🔄 Automatic Shift Rotation

- Scheduler automatically rotates shifts periodically
- Dynamic access restriction based on current shift

---

## 🧠 Rule Engine Security

Custom security rules implemented:

- Nurse cannot approve report without doctor signature
- Auto logout for suspicious activity
- Restrict excessive vitals updates
- Access validation using JWT token

---

# 📋 Nurse Module

## Features

- View Dashboard
- Approve Patient Reports
- Update Vitals
- Add Nurse Notes
- View Doctor Instructions
- Manage Patient Admission & Discharge
- Medicine Stock Access

---

# 👨‍⚕️ Doctor Module

## Features

- View Dashboard
- View Patients
- Prescribe Medicines
- Sign Reports
- Access based on shift timing

---

# 👩‍💼 Receptionist Module

## Features

- Create Patients
- Book Appointments
- View Today's Appointments

---

# 👥 Sample Roles

| Role | Access Level |
|------|--------------|
| ADMIN | Full System Access |
| DOCTOR | Medical Access |
| HEAD_NURSE | Nursing Management |
| DEPT_NURSE | Patient Care |
| RECEPTIONIST | Appointment & Patient Entry |

---

# ⚙️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Backend Development |
| Spring Boot | REST API Development |
| Spring Security | Authentication & Authorization |
| JWT | Token-Based Security |
| MySQL | Database |
| Hibernate / JPA | ORM |
| Maven | Dependency Management |
| Postman | API Testing |

---

# 🗄️ Database Tables

## Main Tables

- users
- roles
- permissions
- role_permissions
- patients
- reports
- shifts
- user_shift

---

# 📌 Shift Management Logic

## Shift Timings

| Shift | Time |
|-------|------|
| Morning | 6 AM – 2 PM |
| Evening | 2 PM – 10 PM |
| Night | 10 PM – 6 AM |

---

# 🔑 API Endpoints

## Authentication

```http
POST /auth/login
```

---

## Nurse APIs

```http
GET /nurse/dashboard
POST /nurse/update-vitals
POST /nurse/approve-report/{patientId}
POST /nurse/add-notes
```

---

## Doctor APIs

```http
GET /doctor/dashboard
POST /doctor/sign-report
```

---

## Receptionist APIs

```http
GET /reception/dashboard
POST /reception/create-patient
POST /reception/book-appointment
```

---

# 🔐 API Security

All protected APIs require JWT token authentication.

## Example

```http
Authorization: Bearer <JWT_TOKEN>
```

---

# 🧪 Testing

Tested using:

- Postman
- MySQL Workbench

---

# 📂 Project Structure

```bash
src/main/java/com/example/demo
│
├── controller
├── entity
├── model
├── repository
├── security
├── scheduler
├── service
└── config
```

---

# ▶️ How to Run the Project

## 1️⃣ Clone Repository

```bash
git clone https://github.com/your-username/your-repo-name.git
```

---

## 2️⃣ Open Project

Open the project using:

- IntelliJ IDEA
- VS Code

---

## 3️⃣ Configure Database

Update the application.properties file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_database
spring.datasource.username=root
spring.datasource.password=your_password
```

---

# 🗄️ Database Setup

Database dump file is not included in this repository.

Create the required tables manually before running the project.

---

## 4️⃣ Run Application

```bash
mvn spring-boot:run
```

---

# 🔥 Future Enhancements

- Intent-Based Access Control
- IP-Based Restriction
- Audit Logging
- Emergency Access Override
- AI-Based Threat Detection
- OTP Verification
- Multi-Hospital Support

---

# 👩‍💻 Author

## Hamsavarthiny P

Final Year CSE Student  
Mangayarkarasi College of Engineering

---

# 📜 License

This project was developed for educational purposes as part of a final year academic project.