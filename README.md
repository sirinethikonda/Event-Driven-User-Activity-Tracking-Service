# 📊 Event-Driven User Activity Tracking Service

A robust, scalable backend system for tracking user activities in real-time using an event-driven architecture.

## 🏗️ Architecture

This project implements a decoupled producer-consumer pattern using **Spring Boot**, **RabbitMQ**, and **MySQL**.

```mermaid
graph LR
    Client[Client / Postman] -->|HTTP POST /api/v1/events/track| Producer[Producer Service]
    Producer -->|Publish Event| RabbitMQ[(RabbitMQ Exchange)]
    
    subgraph "Async Processing"
    RabbitMQ -->|Consume Message| Consumer[Consumer Service]
    Consumer -->|Save Activity| DB[(MySQL Database)]
    end
```

## 🚀 Features

-   **Microservices Architecture**: Separate services for ingestion (Producer) and processing (Consumer).
-   **High Availability**: Asynchronous message processing via RabbitMQ ensures system resilience.
-   **Data Persistence**: Reliable storage of activity logs in MySQL.
-   **Containerized**: Fully dockerized environment for consistent deployment.

## 🛠️ Tech Stack

-   **Backend**: Java 17, Spring Boot 3
-   **Messaging**: RabbitMQ (AMQP)
-   **Database**: MySQL 8.0
-   **DevOps**: Docker, Docker Compose

## ⚡ Getting Started

### Prerequisites

-   **Docker** and **Docker Compose** installed on your machine.

### Installation & Run

1.  **Clone the repository**
    ```bash
    git clone <repository-url>
    cd user-activity-tracking
    ```

2.  **Configure Environment**
    Copy the example environment file:
    ```bash
    cp .env.example .env
    ```
    *(Modify `.env` if you need custom passwords/ports)*

3.  **Start Services**
    Build and launch the entire stack:
    ```bash
    docker-compose up --build -d
    ```

4.  **Verify Deployment**
    -   **Producer Service**: [http://localhost:8000/actuator/health](http://localhost:8000/actuator/health)
    -   **Consumer Service**: [http://localhost:8001/actuator/health](http://localhost:8001/actuator/health)
    -   **RabbitMQ Dashboard**: [http://localhost:15672](http://localhost:15672) (User: `guest`, Pass: `guest`)

## 📡 API Reference

### Track Activity Event

Push a new user activity event to the system.

-   **Endpoint**: `POST /api/v1/events/track`
-   **Content-Type**: `application/json`

#### Request Body Examples

**1. Login Event**
```json
{
  "user_id": 101,
  "event_type": "LOGIN",
  "timestamp": "2024-03-27T10:00:00Z",
  "metadata": {
    "ip_address": "192.168.1.5",
    "device_type": "mobile",
    "os": "Android 14"
  }
}
```

**2. Pageview Event**
```json
{
  "user_id": 101,
  "event_type": "PAGEVIEW",
  "timestamp": "2024-03-27T10:05:00Z",
  "metadata": {
    "page_url": "/dashboard",
    "referrer": "/login",
    "session_id": "sess_987654321"
  }
}
```

**3. Click Event**
```json
{
  "user_id": 101,
  "event_type": "CLICK",
  "timestamp": "2024-03-27T10:06:30Z",
  "metadata": {
    "element_id": "btn_upgrade_plan",
    "page_url": "/dashboard"
  }
}
```

**4. Logout Event**
```json
{
  "user_id": 101,
  "event_type": "LOGOUT",
  "timestamp": "2024-03-27T10:30:00Z",
  "metadata": {
    "session_duration_seconds": 1800,
    "reason": "user_initiated"
  }
}
```

#### Success Response
-   **Code**: `202 Accepted`
-   **Body**: `{"message": "Event received successfully"}`

## 📁 Project Structure

```bash
user-activity-tracking/
├── producer-service/    # Ingests events & sends to RabbitMQ
├── consumer-service/    # Reads from RabbitMQ & saves to MySQL
├── db/                  # Database initialization scripts
├── docker-compose.yml   # Container orchestration
               
```


## 📸 Screenshots Gallery

### 🐰 RabbitMQ & Infrastructure
| | |
|---|---|
| ![RabbitMQ Dashboard](docs/images/final_screenshot_1.png) | ![RabbitMQ Queues](docs/images/final_screenshot_2.png) |

### 🏥 Service Health Checks
| | |
|---|---|
| ![Producer Health](docs/images/final_screenshot_3.png) | ![Consumer Health](docs/images/final_screenshot_4.png) |

### 📝 Activity Events (Login, Logout, PageView, Click)
| | |
|---|---|
| ![Login Event](docs/images/final_screenshot_5.png) | ![PageView Event](docs/images/final_screenshot_6.png) |
| ![Click Event](docs/images/final_screenshot_7.png) | ![Logout Event](docs/images/final_screenshot_8.png) |

