# Weather Notification System

## Project Description
A **web application** for displaying and managing weather data for **Astana city** using various data sources and update strategies.

---

## Technologies
**Backend:** Spring Boot, Spring MVC, Spring Data JPA, Spring WebSocket  
**Frontend:** HTML, CSS, JavaScript, STOMP over WebSocket  
**Database:** H2 in-memory database  
**External APIs:** OpenWeatherMap, Gismeteo (parsing)  
**Libraries:** Jsoup (parsing), SockJS, Stomp.js

---

## Architecture and Patterns

### Design Patterns Used
- **Strategy Pattern** – various strategies for obtaining weather data  
- **Observer Pattern** – notifying subscribers about changes  
- **Factory Pattern** – creating strategy objects  
- **MVC Pattern** – code organization  
- **Repository Pattern** – data access abstraction  
- **Singleton Pattern** – services as Spring beans

---

## Functionality

### Data Retrieval Strategies
- **Real Weather API** – real data via OpenWeatherMap API  
- **Gismeteo Astana** – data parsing from Gismeteo website  
- **Random Data** – random data generation  
- **Scheduled Data** – fixed demo data  
- **Manual Data** – manual data input

### Key Features
- Automatic data updates every **30 seconds**  
- Manual data update requests  
- Real-time strategy switching  
- WebSocket for instant updates  
- Data persistence in database  
- External API testing

---

## Installation and Setup

### Requirements
- Java **17** or higher  
- Maven **3.6** or higher  
- Internet connection for external APIs

### Running the Application
```bash
# Clone the repository
git clone <repository-url>

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

Open in browser: **http://localhost:8081**

---

## API Endpoints

### Main Endpoints
| Method | Endpoint | Description |
|--------|-----------|-------------|
| GET | / | Main application page |
| POST | /api/weather/update | Request data update |
| POST | /api/weather/strategy/{strategyType} | Switch strategy |
| POST | /api/weather/manual | Set manual data |
| GET | /api/weather/current | Get current data |
| GET | /api/test/openweather | Test OpenWeatherMap API |
| GET | /api/test/gismeteo | Test Gismeteo parsing |

### WebSocket Endpoints
| Endpoint | Description |
|-----------|--------------|
| /ws-weather | WebSocket connection |
| /app/request-update | Update request via WebSocket |
| /topic/weather-updates | Subscribe to updates |

---

## Project Structure
```
src/main/java/org/example/
├── config/
│   ├── AsyncConfig
│   ├── ObserverConfig
│   └── WebSocketConfig
├── controller/
│   ├── TestController
│   ├── WeatherController
│   └── WebSocketController
├── model/
│   ├── StrategyType
│   ├── WeatherData
│   └── WeatherUpdateMessage
├── repository/
│   └── WeatherRepository
├── scheduler/
│   └── WeatherUpdateScheduler
├── service/
│   ├── observer/
│   │   ├── DatabaseObserver
│   │   ├── Observer
│   │   └── WebSocketObserver
│   ├── strategy/
│   │   ├── GismeteoAstanaStrategy
│   │   ├── ManualUpdateStrategy
│   │   ├── OpenWeatherStrategy
│   │   ├── RealTimeUpdateStrategy
│   │   ├── ScheduledUpdateStrategy
│   │   ├── StrategyFactory
│   │   └── UpdateStrategy
│   └── WeatherStationService
└── WeatherNotificationApplication
```

---

## Configuration

### Application Settings (application.properties)
```properties
server.port=8081
spring.datasource.url=jdbc:h2:mem:weatherdb
spring.h2.console.enabled=true
spring.jpa.hibernate.ddl-auto=create-drop
```

### H2 Console Access
- URL: http://localhost:8081/h2-console  
- JDBC URL: jdbc:h2:mem:weatherdb  
- User: sa  
- Password: (empty)

---

## Usage

### Web Interface
The application provides a user-friendly web interface with:
- Current Status – shows active strategy and API status  
- Testing Section – buttons to test data sources  
- Control Buttons – strategy switching and manual updates  
- Weather Updates – real-time display of weather data  

### Available Strategies
- **Real Weather API** – accurate, real-time data  
- **Gismeteo Astana** – parsed data from Gismeteo website  
- **Random Data** – generated random data  
- **Scheduled Data** – consistent demo data  
- **Manual Data** – allows custom input  

---

## Development

### Adding New Strategies
1. Implement the `UpdateStrategy` interface  
2. Add new enum value to `StrategyType`  
3. Update `StrategyFactory`  
4. Add frontend button in HTML  

### Adding New Observers
1. Implement the `Observer` interface  
2. Register it in `WeatherStationService`  

---

## Troubleshooting

### Common Issues

**OpenWeatherMap API not working:**
- Check internet connection  
- Verify API key  
- Ensure access to `api.openweathermap.org`  

**Gismeteo parsing fails:**
- Website structure may have changed  
- Check if site is accessible  
- Update CSS selectors in `GismeteoAstanaStrategy`  

**WebSocket connection issues:**
- Check browser WebSocket support  
- Verify `STOMP.js` and `SockJS` are loaded  
- Check firewall settings  

---

## License
This project is for **educational purposes** only.
