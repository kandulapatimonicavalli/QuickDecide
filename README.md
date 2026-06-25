# QuickDecide

An anti-indecision restaurant picker REST API built with **Java 17** and **Spring Boot 3**.

Can't decide where to eat? Add your favorite spots and let **Spin** pick one at random — optionally filtered by cuisine type.

## Features

- Add and list restaurants (name, cuisine type, price rating 1–3)
- Filter restaurants by cuisine type
- **Spin** endpoint — randomly selects one restaurant from the list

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
├── Restaurant.java               # Entity (database model)
├── RestaurantRepository.java     # Data access layer
└── RestaurantController.java     # REST API endpoints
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

| Method | URL | Description |
|--------|-----|-------------|
| `POST` | `/api/restaurants` | Add a new restaurant |
| `GET` | `/api/restaurants` | Get all restaurants |
| `GET` | `/api/restaurants?cuisineType=Italian` | Filter by cuisine |
| `GET` | `/api/restaurants/spin` | Random pick (all) |
| `GET` | `/api/restaurants/spin?cuisineType=Italian` | Random pick (filtered) |

### Example POST body

```json
{
  "name": "Pizza Palace",
  "cuisineType": "Italian",
  "priceRating": 2
}
```

`priceRating`: `1` = $, `2` = $$, `3` = $$$

## Testing

Use **Postman** or any HTTP client:

1. `POST http://localhost:8080/api/restaurants` with JSON body above
2. `GET http://localhost:8080/api/restaurants` to list all
3. `GET http://localhost:8080/api/restaurants/spin` to spin

## H2 Console (optional)

While the app is running: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:quickdecide`
- Username: `sa`
- Password: *(leave empty)*
