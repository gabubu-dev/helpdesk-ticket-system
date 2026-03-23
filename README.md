# Help Desk Ticket System 🎫

A RESTful help desk ticket management API built with Java Spring Boot and SQLite. Supports full ticket lifecycle management including creation, assignment, priority tracking, and status updates.

## Features

- **Full CRUD REST API** for ticket management
- **Priority levels**: LOW, MEDIUM, HIGH, CRITICAL
- **Status tracking**: OPEN → IN_PROGRESS → WAITING_ON_USER → RESOLVED → CLOSED
- **Technician assignment** with automatic status updates
- **Priority queue endpoint** - returns open tickets sorted by urgency
- **Dashboard stats** endpoint for ticket counts by status
- **SQLite backend** - zero-config, file-based database
- Input validation with detailed error messages
- CORS-enabled for frontend integration

## Tech Stack

- Java 17
- Spring Boot 3.2
- Spring Data JPA / Hibernate
- SQLite (via sqlite-jdbc)
- Lombok
- Maven

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+

### Build & Run

```bash
git clone https://github.com/kevinmenay/helpdesk-ticket-system.git
cd helpdesk-ticket-system

# Build the project
mvn clean package -DskipTests

# Run the application
java -jar target/helpdesk-ticket-system-1.0.0.jar
```

The API will start on `http://localhost:8080`. A SQLite database file (`helpdesk.db`) is created automatically.

## API Reference

### Tickets

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/tickets` | List all tickets |
| GET | `/api/v1/tickets?status=OPEN` | Filter by status |
| GET | `/api/v1/tickets?priority=HIGH` | Filter by priority |
| GET | `/api/v1/tickets?assignedTo=john` | Filter by assignee |
| GET | `/api/v1/tickets/{id}` | Get ticket by ID |
| POST | `/api/v1/tickets` | Create new ticket |
| PUT | `/api/v1/tickets/{id}` | Update ticket |
| PATCH | `/api/v1/tickets/{id}/assign` | Assign to technician |
| PATCH | `/api/v1/tickets/{id}/close` | Close ticket |
| DELETE | `/api/v1/tickets/{id}` | Delete ticket |
| GET | `/api/v1/tickets/queue` | Priority queue (open, sorted) |
| GET | `/api/v1/tickets/stats` | Ticket statistics |

### Create Ticket

```bash
curl -X POST http://localhost:8080/api/v1/tickets \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Cannot connect to VPN",
    "description": "Getting timeout errors when trying to connect to company VPN from home.",
    "priority": "HIGH",
    "reporterName": "Jane Smith",
    "reporterEmail": "jane.smith@company.com",
    "category": "Network"
  }'
```

**Response:**
```json
{
  "id": 1,
  "title": "Cannot connect to VPN",
  "description": "Getting timeout errors when trying to connect to company VPN from home.",
  "priority": "HIGH",
  "status": "OPEN",
  "reporterName": "Jane Smith",
  "reporterEmail": "jane.smith@company.com",
  "assignedTo": null,
  "category": "Network",
  "createdAt": "2024-03-15T09:30:00",
  "updatedAt": "2024-03-15T09:30:00",
  "resolvedAt": null
}
```

### Assign Ticket

```bash
curl -X PATCH http://localhost:8080/api/v1/tickets/1/assign \
  -H "Content-Type: application/json" \
  -d '{"assignedTo": "Kevin Menay"}'
```

### Get Priority Queue

```bash
curl http://localhost:8080/api/v1/tickets/queue
```

Returns open tickets sorted by priority (CRITICAL → HIGH → MEDIUM → LOW).

### Get Stats

```bash
curl http://localhost:8080/api/v1/tickets/stats
```

```json
{
  "open": 12,
  "inProgress": 5,
  "resolved": 48,
  "closed": 103,
  "total": 168
}
```

## Project Structure

```
src/
└── main/
    ├── java/com/kevinmenay/helpdesk/
    │   ├── HelpdeskApplication.java
    │   ├── controller/
    │   │   └── TicketController.java
    │   ├── model/
    │   │   └── Ticket.java
    │   ├── repository/
    │   │   └── TicketRepository.java
    │   └── service/
    │       └── TicketService.java
    └── resources/
        └── application.properties
```

## Configuration

Edit `src/main/resources/application.properties`:

```properties
# Change database location
spring.datasource.url=jdbc:sqlite:/path/to/helpdesk.db

# Change server port
server.port=9090
```

## License

MIT License - See [LICENSE](LICENSE) for details.
