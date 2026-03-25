# Minimal Booking Engine

Microservicio REST para la gestión de reservas de asientos en vuelos, desarrollado con Spring Boot 3 como desafío técnico de nivel Senior.

## Stack

- **Java 17**
- **Spring Boot 3.4.3**
- **Spring Data JPA** + **Hibernate 6**
- **Spring Validation** (`jakarta.validation`)
- **H2** (base de datos en memoria)
- **JUnit 5** + **Mockito**
- **Maven**

---

## Arquitectura

```
src/
├── controller/
│   ├── BookingController.java       # Endpoints REST
│   └── GlobalExceptionHandler.java  # Manejo centralizado de errores
├── dto/
│   ├── BookingRequest.java          # Input para crear reservas
│   ├── BookingResponse.java         # Output de confirmación
│   ├── ErrorDTO.java                # Estructura de errores con timestamp
│   └── FlightDTO.java               # Representación de vuelos
├── exceptions/
│   ├── FlightFullException.java
│   ├── FlightNotFoundException.java
│   └── NoFlightsException.java
├── models/
│   ├── Flight.java                  # Entidad JPA con @Version (optimistic locking)
│   └── Booking.java                 # Entidad JPA
├── repository/
│   ├── FlightRepository.java        # Incluye query de vuelos disponibles + lock optimista
│   └── BookingRepository.java
└── service/
    ├── FlightService.java
    └── BookingService.java          # Lógica de negocio + @Transactional
```

---

## API Endpoints

### `GET /api/v1/flights`
Retorna la lista de vuelos con **asientos disponibles** (capacidad no alcanzada).

**Response 200:**
```json
[
  {
    "idVuelo": "uuid",
    "origen": "EZE",
    "destino": "SCL",
    "capacidadTotal": 10
  }
]
```

**Response 404** — No hay vuelos disponibles:
```json
{
  "error": "No Flights Available",
  "message": "No se encontraron vuelos disponibles",
  "timestamp": "2026-03-25T10:00:00"
}
```

---

### `POST /api/v1/bookings`
Crea una nueva reserva para un vuelo.

**Request:**
```json
{
  "flight": {
    "idVuelo": "uuid-del-vuelo"
  },
  "passengerName": "Juan Pérez"
}
```

**Response 200:**
```json
{
  "message": "Reserva creada exitosamente"
}
```

**Response 400** — Vuelo lleno:
```json
{
  "error": "Flight Full",
  "message": "No hay asientos disponibles para este vuelo",
  "timestamp": "2026-03-25T10:00:00"
}
```

**Response 400** — Validación fallida:
```json
{
  "error": "Validation Error",
  "message": "passengerName: El nombre del pasajero no puede ser nulo o vacío",
  "timestamp": "2026-03-25T10:00:00"
}
```

**Response 404** — Vuelo no encontrado:
```json
{
  "error": "Flight Not Found",
  "message": "Vuelo no encontrado",
  "timestamp": "2026-03-25T10:00:00"
}
```

---

## Reglas de Negocio

- `GET /flights` devuelve **solo vuelos con asientos disponibles** (reservas actuales < capacidad total).
- `POST /bookings` rechaza la reserva con **400** si el vuelo está completo.
- El campo `passengerName` es **obligatorio y no puede estar vacío** (`@NotBlank`).
- El campo `flight` es **obligatorio** (`@NotNull`).

---

## Decisiones Técnicas

### DTOs
Las entidades JPA nunca se exponen directamente en los endpoints. Todo el tráfico de red usa DTOs (`FlightDTO`, `BookingRequest`, `BookingResponse`, `ErrorDTO`).

### Validación
Se usa `jakarta.validation` con `@Valid` en el controller. Los errores de validación son capturados por el `GlobalExceptionHandler` y devueltos como `ErrorDTO` con HTTP 400.

### Manejo de Errores
`@ControllerAdvice` centraliza el manejo de excepciones. No hay try/catch en el controller.

| Excepción | HTTP |
|-----------|------|
| `FlightNotFoundException` | 404 |
| `FlightFullException` | 400 |
| `NoFlightsException` | 404 |
| `MethodArgumentNotValidException` | 400 |
| `HttpMessageNotReadableException` | 400 |
| `Exception` (fallback) | 500 |

### Optimistic Locking
`Flight` tiene un campo `@Version` gestionado por Hibernate. Al crear una reserva, el servicio obtiene el vuelo con `@Lock(LockModeType.OPTIMISTIC)`. Si dos transacciones concurrentes intentan reservar el último asiento, Hibernate detecta el conflicto en el commit y lanza `OptimisticLockException`, evitando overbooking.

### Transaccionalidad
`BookingService.createBooking()` está anotado con `@Transactional`, garantizando atomicidad: si algo falla después de la validación, no se persiste nada.

### Logging
`BookingService` registra en nivel `ERROR` los casos de negocio rechazados: vuelo no encontrado, vuelo lleno e ID nulo.

---

## Testing

El proyecto cuenta con **6 tests** distribuidos en 4 clases:

| Clase | Tipo | Tests |
|-------|------|-------|
| `BookingServiceTest` | Unit (Mockito) | Vuelo no encontrado / Vuelo lleno |
| `BookingControllerTest` | Integration (MockMvc + RANDOM_PORT) | POST con vuelo lleno → 400 |
| `FlightServiceIntegrationTest` | Integration (@SpringBootTest + @Transactional) | Vuelos disponibles / Sin vuelos |
| `FlightServiceTest` | Unit (Mockito) | Sin vuelos disponibles |

### Ejecutar tests
```bash
mvn test
```

### Resultado esperado
```
Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

---

## Configuración

### Base de datos

El proyecto usa **H2 en memoria**. No requiere instalación ni configuración externa.

`application.properties` (entorno por defecto):
```properties
spring.datasource.url=jdbc:h2:mem:proddb
spring.jpa.hibernate.ddl-auto=create-drop
```

`application-test.properties` (perfil `test`):
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=create-drop
```

---

## Cómo ejecutar

**Requisitos:** Java 17, Maven 3.6+

```bash
# Clonar el repositorio
git clone https://github.com/mattsalis/Minimal-Booking-Engine.git
cd Minimal-Booking-Engine

# Compilar y ejecutar
mvn spring-boot:run
```

La API queda disponible en `http://localhost:8080/api/v1`.

---

## Ejemplo rápido con curl

```bash
# Listar vuelos disponibles
curl http://localhost:8080/api/v1/flights

# Crear una reserva
curl -X POST http://localhost:8080/api/v1/bookings \
  -H "Content-Type: application/json" \
  -d '{"flight": {"idVuelo": "<uuid>"}, "passengerName": "Juan Pérez"}'
```

