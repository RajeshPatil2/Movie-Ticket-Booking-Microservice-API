**PROJECT NAME:**
**Movie Ticket Booking Microservice API**


**PROJECT TYPE:**
**Spring Boot Microservice Application**

**DESCRIPTION:**
This project is a Movie Ticket Booking Microservice developed using Spring Boot.
It provides REST APIs to manage movie details and ticket booking operations.
The application follows layered architecture (Controller, Service, Repository).
It is integrated with MySQL database and uses Spring Data JPA for persistence.
The project is designed to demonstrate real-time microservice development skills.

**TECHNOLOGIES USED:**
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- Spring Web (REST API)
- Spring Cloud Config
- Eureka Client
- MySQL
- Maven
- Git & GitHub

**MODULES:**
**1. Movie Management**
   - Add movie details
   - View all movies
   - Get movie by ID
   - Update movie details
   - Delete movie

**2. Booking Management**
   - Book movie tickets
   - View all bookings
   - Get booking by ID
   - Update booking details
   - Cancel booking

**ARCHITECTURE:**
- Controller Layer: Handles REST requests
- Service Layer: Business logic implementation
- Repository Layer: Database operations using JPA
- Model Layer: Entity classes

**PORT & ENDPOINTS:**
- POST   /postMovie
- GET    /getMovies
- GET    /getMovie/{movieId}
- PUT    /updateMovie/{movieId}
- DELETE /deleteMovie/{movieId}

- POST   /postBooking
- GET    /getBookings
- GET    /getBookings/{bookingId}
- PUT    /updateBooking/{bookingId}
- DELETE /deleteBooking/{bookingId}


