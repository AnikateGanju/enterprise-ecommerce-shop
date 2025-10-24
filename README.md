# E-commerce REST Demo (Spring Boot 3, Java 21)

Runs on **http://localhost:8080** with in-memory H2.

## Run
```bash
# with Maven installed:
mvn spring-boot:run

# or build and run:
mvn -q -DskipTests package && java -jar target/ecommerce-demo-0.0.1.jar
```

## Core Endpoints

- `GET /api/products` (pagination)
- `GET /api/products/{id}`
- `POST /api/products`
- `PATCH /api/products/{id}`
- `DELETE /api/products/{id}`

- `GET /api/customers`
- `POST /api/customers`

- `GET /api/customers/{id}/cart`
- `POST /api/customers/{id}/cart/items`
- `DELETE /api/customers/{id}/cart/items/{cartItemId}`
- `DELETE /api/customers/{id}/cart`
- `POST /api/orders/customer/{id}/checkout`

- `GET /api/orders`
- `GET /api/orders/{id}`
- `GET /api/orders/customer/{customerId}`

## Quick Demo via cURL
```bash
# list products
curl http://localhost:8080/api/products

# create customer
curl -X POST http://localhost:8080/api/customers -H "Content-Type: application/json" -d '{"name":"Charlie","email":"charlie@example.com"}'

# add to cart (product id 1, qty 2) for customer 1
curl -X POST http://localhost:8080/api/customers/1/cart/items -H "Content-Type: application/json" -d '{"productId":1,"quantity":2}'

# checkout
curl -X POST http://localhost:8080/api/orders/customer/1/checkout
```
