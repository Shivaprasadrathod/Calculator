# Enhanced Web-accessible Calculator

## Features
- Basic arithmetic: +, -, *, /
- Scientific operations: sqrt, exp, factorial, log, sin, cos, tan
- Unit conversions: temperature (C/F/K), distance (m/km/mi), currency (USD/EUR/INR)
- Input validation and error handling
- Simple web UI (HTML/CSS/JS)
- REST API backend (Java Spring Boot)
- Calculation history (last 10)

## How to Run
1. Make sure you have Java 8+ and Maven installed.
2. Build and run the Spring Boot app:
   ```
mvn spring-boot:run
   ```
   or
   ```
   mvn package
   java -jar target/*.jar
   ```
3. Open your browser at [http://localhost:8080](http://localhost:8080)

## API Endpoints
- `POST /api/calculator/basic` — `{ "expression": "5+3*2" }`
- `POST /api/calculator/scientific` — `{ "function": "sqrt", "number": "9" }`
- `POST /api/calculator/convert` — `{ "from": "C", "to": "F", "value": "100" }`

## Frontend
- Open `src/main/resources/static/index.html` in browser (served automatically by Spring Boot)

## Deployment
- Deploy as a JAR (Spring Boot) or WAR (Tomcat)
- No external dependencies required

## User Manual
- Select mode, enter values, click Calculate
- See result and history below

## Test Cases
- Try valid and invalid inputs for each mode
- Check error handling (e.g. division by zero, invalid units)
