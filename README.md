# 🚗 AI-Powered Smart Parking System

**An Intelligent Parking Management Solution | Java • Swing • JDBC • MySQL • AI**

## 📌 Project Overview

The **AI-Powered Smart Parking System** is a Java-based desktop application designed to modernize and simplify parking management through automation and AI-powered assistance.

The system provides an integrated platform for managing parking slots, vehicle registration, parking bookings, entry and exit operations, and administrative activities. It also incorporates an AI-powered chatbot to assist users with parking-related queries and provide intelligent information through a conversational interface.

By combining Java application development, database management, QR code technology, and AI-powered assistance, the system aims to deliver a more efficient, organized, and user-friendly parking management experience.

## ✨ Key Features

### 🤖 AI-Powered Parking Chatbot
- Conversational assistance for parking-related queries.
- Natural-language interaction for a user-friendly experience.
- Intelligent parking information and assistance.
- Integration with parking-related application data.

### 🅿️ Smart Parking Management
- Parking slot availability and occupancy tracking.
- Vehicle registration and management.
- Parking booking and slot management.
- Automated parking entry and exit management.
- Parking record management.

### 📱 QR Code Integration
- QR code generation for parking operations.
- QR code scanning functionality.
- QR-based vehicle identification and parking workflow.

### 👨‍💼 Admin Dashboard
- Centralized parking management.
- Vehicle registration and record management.
- Monitoring parking activities.
- Administrative controls and theft alerts.

### 📧 Email Integration
- Email functionality using Jakarta Mail.
- Application-related email notifications.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core Application Development |
| Java Swing | Desktop GUI Development |
| JDBC | Database Connectivity |
| MySQL | Relational Database Management |
| ZXing | QR Code Generation and Scanning |
| Jakarta Mail | Email Integration |
| Apache NetBeans | Development Environment |

## 🏗️ Project Architecture

The application follows a modular structure to separate user interfaces, business operations, database connectivity, and utility functionality.

```text
AI-Powered-Smart-Parking-System/
│
├── src/
│   ├── admin/
│   │   ├── Dashboard.java
│   │   ├── Records.java
│   │   ├── RegisterVehicle.java
│   │   └── TheftAlerts.java
│   │
│   ├── chatbot/
│   │   └── ParkingChatBot.java
│   │
│   ├── database/
│   │   └── DBConnection.java
│   │
│   ├── login/
│   │   ├── Login.java
│   │   └── Register.java
│   │
│   ├── main/
│   │   └── Main.java
│   │
│   ├── model/
│   │   └── Vehicle.java
│   │
│   ├── parking/
│   │   ├── EntryGate.java
│   │   └── ExitGate.java
│   │
│   ├── qr/
│   │   ├── GenerateQR.java
│   │   └── ScanQR.java
│   │
│   └── util/
│       ├── EmailSender.java
│       ├── EmailUtil.java
│       ├── UIStyle.java
│       └── Validation.java
│
├── nbproject/
├── .gitignore
├── build.xml
└── manifest.mf
```

## ⚙️ Installation and Setup

### Prerequisites

- Java JDK
- Apache NetBeans IDE
- MySQL Server
- Required external JAR dependencies

### Steps to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/DivyanshGaur17/AI-Powered-Smart-Parking-System.git
   ```

2. Open Apache NetBeans IDE.

3. Select **File → Open Project** and choose the cloned project folder.

4. Create and configure the required MySQL database.

5. Update the database connection settings in `DBConnection.java`.

6. Configure the required external libraries and dependencies.

7. Configure the AI chatbot credentials or API settings if required by your implementation.

8. Run the project using the main application class:

   ```text
   src/main/Main.java
   ```

## 🔒 Security Considerations

- Keep database credentials private.
- Never commit API keys, email passwords, or sensitive configuration files.
- Use environment variables or external configuration for sensitive information.

## 🚀 Future Enhancements

- Advanced AI-based parking recommendations.
- Predictive parking availability.
- Intelligent parking slot allocation.
- Enhanced analytics and reporting.
- Improved real-time parking monitoring.

## 👨‍💻 Developer

**Divyansh Gaur**

- GitHub: [DivyanshGaur17](https://github.com/DivyanshGaur17)
- LinkedIn: [Divyansh Gaur](https://linkedin.com/in/divyanshgaur03)

---

⭐ If you find this project interesting, consider giving the repository a star!

**Project:** AI-Powered Smart Parking System  
**Category:** Java Desktop Application | Smart Parking | AI Integration
