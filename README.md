🛒 Microservices-Based E-Commerce Platform


📌 Overview
This project is a scalable, microservices-based E-Commerce platform designed to support the core functionalities of a modern online shopping system.
It features Product Catalog, Payment Gateway Integration, Order Management, Notification Service, and more — all built with Spring Boot and Spring Cloud for high scalability and modularity.

🛠 Tech Stack

| Category            | Tools & Frameworks        |
| --------------------| ------------------------- |
| Backend Framework   | Spring Boot, Spring Cloud |
| Database            | MySQL                     |
| Caching             | Redis                     |
| Payment Gateway     | Razorpay , Stripe         |


📊 Performance Optimization

1. Redis Caching: Reduced API latency from ~500ms to ~50ms for static product data.
2. ElasticSearch: Reduced product search time drastically with indexed queries.
3. Event-Driven Email Service: Asynchronous, scalable notification handling.


Core Services:

1. Product Service(Completed)
2. Order Service (Ongoing)
3. Payment Service(Completed)
4. Notification Service (Ongoing)
5. Email Service (Event-Driven) (Ongoing)

⚙️ Installation & Setup
1️⃣ Clone the Repository

```bash
git clone https://github.com/tanmaybhurkunde/ProductService2025.git
cd ProductService2025
```

2️⃣ Start Dependencies

Make sure you have MySQL, Redis, Kafka, and ElasticSearch running locally or in Docker.

Example with Docker Compose:
```bash
docker-compose up -d
```
3️⃣ Configure Environment Variables

Update application.yml or .env with:

# Database Configuration
```bash 
spring.datasource.url=jdbc:mysql://<DB_HOST>:<DB_PORT>/<DB_NAME>
spring.datasource.username=<DB_USERNAME>
spring.datasource.password=<DB_PASSWORD>

# Redis Configuration
redis.host=<REDIS_HOST>
redis.port=<REDIS_PORT>

# Razorpay Payment Gateway
razorpay.api.key=<YOUR_RAZORPAY_KEY>
razorpay.api.secret=<YOUR_RAZORPAY_SECRET>


4️⃣ Run the Services
mvn clean install
mvn spring-boot:run
```
