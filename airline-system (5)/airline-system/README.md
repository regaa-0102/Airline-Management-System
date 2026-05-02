# ✈ AeroDesk — Airline Management System

A full-stack airline booking system built with **Spring Boot + SQLite + Vanilla JS**.

---

## 🛠 Prerequisites

- **Java 17+** → [Download](https://adoptium.net/)
- **Maven 3.8+** OR use the included `mvnw` wrapper
- No database setup needed — SQLite file is auto-created!

---

## 🚀 Running the App (Windows)

```cmd
cd airline-system
.\mvnw.cmd spring-boot:run
```

Then open your browser at: **http://localhost:8081**

> If `.\mvnw.cmd` fails, use: `mvn spring-boot:run`

---

## 📁 Project Structure

```
airline-system/
├── pom.xml                          ← Maven dependencies
├── mvnw.cmd                         ← Windows Maven wrapper
├── airline.db                       ← SQLite database (auto-created on first run)
└── src/
    └── main/
        ├── java/com/airline/
        │   ├── AirlineApplication.java     ← Main entry point
        │   ├── model/
        │   │   ├── Flight.java             ← Flight entity
        │   │   └── Booking.java            ← Booking entity
        │   ├── repository/
        │   │   ├── FlightRepository.java
        │   │   └── BookingRepository.java
        │   ├── service/
        │   │   ├── FlightService.java      ← Business logic
        │   │   └── BookingService.java
        │   └── controller/
        │       ├── FlightController.java   ← REST API
        │       └── BookingController.java
        └── resources/
            ├── application.properties     ← Config (port, DB)
            └── static/
                └── index.html             ← Frontend UI
```

---

## 🌐 REST API Endpoints

### Flights
| Method | URL | Description |
|--------|-----|-------------|
| GET    | /api/flights | Get all flights |
| GET    | /api/flights/{id} | Get flight by number |
| POST   | /api/flights | Add new flight |
| PUT    | /api/flights/{id} | Edit flight |
| DELETE | /api/flights/{id} | Delete flight |

### Bookings
| Method | URL | Description |
|--------|-----|-------------|
| GET    | /api/bookings | Get all bookings |
| GET    | /api/bookings/{id} | Get booking by ID |
| POST   | /api/bookings | Create booking |
| PUT    | /api/bookings/{id} | Update booking seats |
| PUT    | /api/bookings/{id}/cancel | Cancel booking |

---

## 📦 Sample POST /api/flights

```json
{
  "flightNumber": "AI-101",
  "airlineName": "Air India",
  "origin": "Chennai",
  "destination": "Mumbai",
  "departureTime": "2024-12-25 09:30",
  "totalSeats": 180,
  "price": 4500
}
```

## 📦 Sample POST /api/bookings

```json
{
  "flightNumber": "AI-101",
  "passengerName": "Arjun Sharma",
  "passengerEmail": "arjun@email.com",
  "seats": 2
}
```

---

## 💾 Database

Data is stored in `airline.db` (SQLite file) in the project root.  
It persists across restarts automatically.  
To reset: just delete `airline.db` and restart.

---

## 🎨 Features

- ✅ Add / Edit / Delete Flights
- ✅ View Flight Details with seat occupancy bar
- ✅ Create Bookings with passenger info
- ✅ Edit Booking seat count
- ✅ Cancel Bookings (seats restored automatically)
- ✅ Dashboard with live stats & recent activity
- ✅ Search/filter flights and bookings
- ✅ Persistent SQLite database
