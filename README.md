# Hotel Room Booking System

A console-based Java program that books hotel rooms by room type or room number, calculates the bill for a stay, and handles booking errors with custom exceptions.

## Features

- Book the first available room of a chosen type (standard or deluxe)
- Book a specific room by its number
- Calculate the bill for a number of nights, with different rates per room type
- Clear error messages for unavailable rooms and invalid room numbers
- Menu-driven input that re-prompts on invalid entries

## Java Concepts Used

| Concept | Where it appears |
|---|---|
| Interface | `Billable` defines `calculateBill(int nights)` |
| Classes and objects | `Room`, `Hotel`, `Main` |
| Inheritance | `StandardRoom` and `DeluxeRoom` extend `Room` |
| Method overloading | `Hotel.book(Room)` and `Hotel.book(Room, int)` |
| Method overriding | `DeluxeRoom.calculateBill()` charges 2000 per night instead of 1000 |
| Custom checked exceptions | `RoomUnavailableException`, `InvalidRoomException` |
| Exception handling | `try-catch-finally` in `Main` |

## Project Structure

All files are in one folder with no `package` statements, so no imports are needed.

```
miniproject2/
├── Billable.java
├── Room.java
├── StandardRoom.java
├── DeluxeRoom.java
├── RoomUnavailableException.java
├── InvalidRoomException.java
├── Hotel.java
└── Main.java
```

## Requirements

- Java JDK 8 or later
- Command Prompt, PowerShell, or VS Code terminal

## How to Run

1. Open a terminal in the project folder.
2. Compile all files: `javac *.java`
3. Run the program: `java Main`

## Sample Usage

```
1. Book by room type
2. Book by room number
3. Exit
Choose an option: 1
Enter room type (standard/deluxe): standard
Room 1 (Standard) booked.
Enter number of nights: 2
Total bill: 2000.0
Booking process complete
```

## Hotel Rooms

The hotel starts with three rooms:

| Room number | Type |
|---|---|
| 1 | Standard |
| 2 | Deluxe |
| 3 | Standard |

## Billing Rates

| Room type | Rate per night |
|---|---|
| Standard | 1000 |
| Deluxe | 2000 |

## Author

Sujan K B, USN 4AL25CS167, CSE, Alva's Institute of Engineering and Technology (VTU)
