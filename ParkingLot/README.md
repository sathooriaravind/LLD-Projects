# Parking Lot — Low Level Design (Java)

A clean implementation of the classic Parking Lot LLD problem in Java, demonstrating OOP principles, design patterns, and thread safety.

---

## Features

- Multi-floor parking lot with configurable spots per floor
- Supports multiple vehicle types: Motorcycle, Car, Truck
- Size-based spot matching (e.g., a Motorcycle can park in a Large spot if needed)
- Pluggable pricing via the **Strategy Pattern**
- Thread-safe entry using `ReentrantLock`
- Unique ticket generation with atomic counter

---

## Design

### Class Structure

```
ParkingLot
├── ParkingFloor[]
│   └── ParkingSpot[]  (SMALL / MEDIUM / LARGE)
├── PricingStrategy  (interface)
│   └── HourlyPricing
└── activeTickets: Map<ticketId, ParkingTicket>

Vehicle (abstract)
├── Car
├── MotorCycle
└── Truck

ParkingTicket
└── holds Vehicle + ParkingSpot + entryTime
```

### Size Compatibility

| Vehicle    | Size | Fits in         |
|------------|------|-----------------|
| Motorcycle | 1    | SMALL, MEDIUM, LARGE |
| Car        | 2    | MEDIUM, LARGE   |
| Truck      | 3    | LARGE only      |

### Design Patterns Used

| Pattern  | Where                                      |
|----------|--------------------------------------------|
| Strategy | `PricingStrategy` → `HourlyPricing`       |
| Template | `Vehicle` (abstract base for all vehicles) |

---

## How It Works

1. **Entry** — `ParkingLot.enter(vehicle)` scans floors in order, finds the first compatible available spot, assigns it, and issues a `ParkingTicket`.
2. **Exit** — `ParkingLot.exit(ticket)` records exit time, calculates fee via the pricing strategy, releases the spot, and removes the ticket.

---

## Running the Demo

```bash
mvn compile exec:java -Dexec.mainClass="org.example.Main"
```

Or run `Main.java` directly from your IDE.

---

## Running Tests

```bash
mvn test
```

Test coverage includes:
- `HourlyPricingTest` — fee calculation edge cases
- `ParkingSpotTest` — size compatibility, assign/release lifecycle
- `ParkingFloorTest` — spot lookup logic
- `ParkingLotTest` — end-to-end entry/exit flow, full lot behaviour

---

## Planned Improvements

- [ ] **Best-fit spot allocation** — currently assigns the first available spot regardless of size; should prefer the smallest compatible spot to avoid wasting larger spots on smaller vehicles
- [ ] **Custom exceptions** — replace raw `RuntimeException` with typed exceptions like `ParkingFullException`
- [ ] **`toString()` on `ParkingTicket` and `Vehicle`** — for readable logging and debugging

---

## Tech Stack

- Java 21
- JUnit Jupiter 5.10.2
- Maven
