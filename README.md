# Vehicle Booking System

A Java application for booking vehicles across different operating environments (land, air, water) with customer management functionality.

## Overview

This project demonstrates object-oriented programming concepts in Java, including:
- Interface implementation
- Abstract classes
- Inheritance hierarchies
- Polymorphism
- Enum types

## Features

- **Vehicle Management**: Add and manage different types of vehicles
- **Customer Booking**: Customers can search and book available vehicles
- **Multiple Vehicle Types**: Support for land, air, and water vehicles
- **Environment Matching**: Vehicles are matched based on operating environment and distance requirements

## Vehicle Types

### Land Vehicles
- **SUV**: Sports Utility Vehicles
- **eCar**: Electric Cars

### Air Vehicles
- **Plane**: Commercial and private aircraft
- **Helicopter**: Rotorcraft vehicles

### Water Vehicles
- **Boat**: Various watercraft
- **Jetski**: Personal watercraft

## Project Structure

```
src/vehicleBooking/
├── Main.java                    # Main entry point
├── Vehicle.java                 # Vehicle interface
├── VehicleBase.java             # Abstract base class
├── VehicleManagement.java       # Manages vehicles and bookings
├── Customer.java                # Customer class
├── OperatingEnvironment.java    # Enum: LAND, WATER, AIR
├── LandVehicle.java             # Abstract land vehicle class
├── AirVehicle.java              # Abstract air vehicle class
├── WaterVehicle.java            # Abstract water vehicle class
├── SUV.java                     # SUV implementation
├── eCar.java                    # Electric car implementation
├── Plane.java                   # Plane implementation
├── Helicopter.java              # Helicopter implementation
├── Boat.java                    # Boat implementation
└── Jetski.java                  # Jetski implementation
```

## How to Run

### Prerequisites
- Java JDK 8 or higher
- A Java IDE (Eclipse, IntelliJ IDEA, VS Code) or command line

### Compilation
```bash
cd src
javac vehicleBooking/*.java
```

### Execution
```bash
java vehicleBooking.Main
```

## Usage Example

The `Main` class demonstrates the booking system:

1. Creates a vehicle management system
2. Adds various vehicles (SUVs, planes, boats, etc.)
3. Creates customers
4. Demonstrates vehicle searches and bookings
5. Shows final booking status

## Technologies Used

- Java (Object-Oriented Programming)
- No external dependencies (pure Java)

## Author

Created as part of Programming 1 course at WHZ (Westsächsische Hochschule Zwickau)

## License

This project is for educational purposes.

