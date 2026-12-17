# Smart-Parking-Lot-Management-System
A Java application that parks and exits vehicles, issues tickets, calculates parking fees and prints receipts. Tickets and parking history are stored in MySQL using JDBC, and a web page (HTML, CSS, JavaScript) shows which parking spots are free or taken.
## Features

- Park a vehicle and issue a parking ticket
- Exit a vehicle, calculate the fee (hours rounded up) and print a receipt
- Different parking rates for each vehicle type
- Plate number format validation using regex
- Duplicate plate numbers are rejected
- Custom exceptions for invalid input and parking rule errors
- Free-spot count shown in the menu
- Tickets and history saved in MySQL (JDBC + DAO pattern)
- Open tickets reloaded from the database at start-up
- Revenue report
- JUnit tests for fee calculation and parking-spot rules
- Web interface showing free and taken spots
## Tech Stack

| Area | Technology |
|---|---|
| Language | Java (OOP, Collections, Enums, Exceptions) |
| Database | MySQL, JDBC, DAO pattern |
| Testing | JUnit |
| Front-end | HTML, CSS (Grid), JavaScript |
| Tools | Eclipse, VS Code, Git, GitHub |
- ## Project Structure

```
Smart-Parking-Lot-Management-System/
├── src/
│   └── Parking/
│       ├── management/     # Vehicle, ParkingSpot, ParkingLot, ParkingTicket, Main
│       └── dao/            # DBConnection, TicketDAO
├── test/                   # JUnit tests
├── parking-ui/             # Web interface
│   ├── index.html
│   ├── style.css
│   └── script.js
└── README.md
```
## Design Highlights

- **Enum for vehicle types** (`Vehicle_type`): blocks invalid types and keeps the rates in one place.
- **HashMap keyed by plate number**: fast ticket lookup and easy duplicate detection.
- **DAO pattern** (`TicketDAO`): keeps SQL code separate from business logic.
- **`db.properties`** file for database settings, so credentials stay out of the source code.

## How to Run

1. Clone the repository:
   ```
   git clone https://github.com/kiruthigashree78-ux/Smart-Parking-Lot-Management-System.git
   ```
2. Open the project in Eclipse (or any Java IDE).
3. Install MySQL and create the database `parking_db` with the tables `parking_spot` and `parking_ticket`.
4. Add your own MySQL details to `db.properties`.
5. Add the MySQL JDBC driver and JUnit to the project's build path.
6. Run `Main.java` to use the console menu.
7. To see the web interface, open `parking-ui/index.html` in a browser.

## Sample Output

```
Free spots: 3
		1.Park a vehicle
		2.Exit a vehicle
		3.Exit program
		4.Today's revenue
Enter choice:1
Enter your name:
John
Enter plate:
TN-34-3453
Enter type (BIKE / CAR / VAN):
bike
Spot allocating.....
		*****Parked in spot:1*****
Free spots: 2
		1.Park a vehicle
		2.Exit a vehicle
		3.Exit program
		4.Today's revenue
Enter choice:2
Enter plate:
TN-34-3453
========== PARKING RECEIPT ==========
Owner        : John
Vehicle      : TN-34-3453 (BIKE)
Spot         : 1
Entry time   : 17-12-2026 11:14
Exit time    : 17-12-2026 11:14
Hours billed : 1
Fee          : Rs. 20.0
=====================================
Free spots: 3
```

## Screenshots
<img width="1356" height="632" alt="image" src="https://github.com/user-attachments/assets/37142970-57cf-4030-91bf-35ec68ab8af3" />


## Limitations
- The web interface currently uses sample data and is not yet connected to the database.
- The application is single-user.

## Future Improvements

- Connect the web interface to real data using Servlets/JSP or a Spring Boot REST API
- Add more reports and search options

## Author

**Kiruthigashree K**
[GitHub](https://github.com/kiruthigashree78-ux) | [LinkedIn](https://linkedin.com/in/kiruthigashree-k)
