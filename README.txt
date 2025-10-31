Hotel Management System – Java OOP Project
Developer: Hafsa Eldakrory
Technologies: Java, Object-Oriented Programming (OOP)

Overview
This project models the operations of a hotel using Java’s object-oriented features. It includes classes for hotel management, rooms, staff, payments, and customers, simulating real business logic and relationships between entities. The system demonstrates inheritance, polymorphism, and encapsulation to create a realistic and maintainable structure.

Features

Room and Capacity Management: Handles multiple room types such as bedrooms and meeting rooms.

Payment System: Supports structured payment handling through a base Payment class.

Staff and Customer Classes: Models interactions between hotel employees and guests.

Modular Architecture: Clear separation of classes for scalability and readability.

Demonstration of OOP Principles: Encapsulation, inheritance, polymorphism, and abstraction.

Installation and Execution

Ensure Java JDK 8 or higher is installed.

Compile the files:
javac *.java

Run the main class:
java Hotel

Project Structure
Hotel-Management-System-Java-OOP-Project/
│
├── Hotel.java (Main application class)
├── Room.java (Base class for different room types)
├── BedRoom.java (Bedroom subclass)
├── MeetingRoom.java (Meeting room subclass)
├── Customer.java (Customer details and interactions)
├── Staff.java (Hotel staff management)
├── Payment.java (Base payment class)
├── Capacity.java (Handles room capacities)
├── bedType.java (Enum for bed categories)
└── User.java (Generic user class for inheritance)

Future Enhancements

Add reservation tracking and check-in/check-out dates.

Implement database connection for customer and booking data.

Create GUI or web interface for easier interaction.

License
This project is for educational and demonstration purposes only.
All rights reserved © 2025 Hafsa Eldakrory.