# QuickDecide

An anti-indecision picker REST API built with **Java 17** and **Spring Boot 3**.

Can't decide where to eat or what to do? Add your favorite **restaurants** and **activities**, then let **Spin** pick one at random — optionally filtered by cuisine or activity type.

## Features

### Restaurants
- Add and list restaurants (name, cuisine type, price rating 1–3)
- Filter restaurants by cuisine type
- **Spin** — randomly selects one restaurant

### Activities
- Add and list activities (name, type — e.g. physical, boardgame, outdoor)
- Filter activities by type
- **Spin** — randomly selects one activity

## Tech Stack

- Java 17
- Spring Boot 3.3
- Spring Web (REST)
- Spring Data JPA
- H2 in-memory database
- Maven

## Project Structure

```
src/main/java/com/quickdecide/
├── QuickDecideApplication.java   # App entry point
├── Restaurant.java               # Restaurant entity
├── RestaurantRepository.java     # Restaurant data access
├── RestaurantController.java     # Restaurant REST endpoints
├── Activity.java                   # Activity entity
├── ActivityRepository.java       # Activity data access
└── ActivityController.java       # Activity REST endpoints
```

## Prerequisites

- Java 17+
- Maven 3.9+

## Run the Application

```bash
cd Java_Project
mvn spring-boot:run
```

Server starts at: `http://localhost:8080`

## API Endpoints

### Restaurants

| Method | URL | Description |
|--------|-----|-------------|
| `POST` | `/api/restaurants` | Add a new restaurant |
| `GET` | `/api/restaurants` | Get all restaurants |
| `GET` | `/api/restaurants?cuisineType=Italian` | Filter by cuisine |
| `GET` | `/api/restaurants/spin` | Random pick (all) |
| `GET` | `/api/restaurants/spin?cuisineType=Italian` | Random pick (filtered) |

**Example POST body:**

```json
{
  "name": "Pizza Palace",
  "cuisineType": "Italian",
  "priceRating": 2
}
```

`priceRating`: `1` = $, `2` = $$, `3` = $$$

---

### Activities

| Method | URL | Description |
|--------|-----|-------------|
| `POST` | `/api/activities` | Add a new activity |
| `GET` | `/api/activities` | Get all activities |
| `GET` | `/api/activities?type=physical` | Filter by type |
| `GET` | `/api/activities/spin` | Random pick (all) |
| `GET` | `/api/activities/spin?type=boardgame` | Random pick (filtered) |

**Example POST body:**

```json
{
  "name": "Bowling",
  "type": "physical"
}
```

**Activity type examples:** `physical`, `boardgame`, `outdoor`, `creative`

## Testing

Use **Postman** or any HTTP client.

**Restaurants:**
1. `POST http://localhost:8080/api/restaurants` with JSON body above
2. `GET http://localhost:8080/api/restaurants` to list all
3. `GET http://localhost:8080/api/restaurants/spin` to spin

**Activities:**
1. `POST http://localhost:8080/api/activities` with JSON body above
2. `GET http://localhost:8080/api/activities` to list all
3. `GET http://localhost:8080/api/activities/spin` to spin

## H2 Console (optional)

While the app is running: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:quickdecide`
- Username: `sa`
- Password: *(leave empty)*

Tables: `restaurant`, `activity`
