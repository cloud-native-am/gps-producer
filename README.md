# GPS Producer

Microservicio productor que recibe coordenadas GPS mediante una API REST y las publica en una cola de RabbitMQ para su procesamiento asincronico.

## Tecnologias

- Java 21
- Spring Boot 4.0.2
- Spring AMQP (RabbitMQ)
- Spring Web
- Lombok
- Maven
- Docker

## Arquitectura

Este servicio forma parte de un patron productor-consumidor:

```
Cliente HTTP --> [GPS Producer] --> RabbitMQ --> [GPS Consumer] --> Oracle DB
```

## Endpoint

| Metodo | Ruta | Descripcion |
|--------|------|-------------|
| POST | `/api/gps/coordenadas` | Recibe una coordenada GPS y la publica en RabbitMQ |

### Request Body

```json
{
  "patente": "ABC123",
  "latitud": -33.456789,
  "longitud": -70.654321
}
```

| Campo | Tipo | Descripcion |
|-------|------|-------------|
| patente | String | Patente del vehiculo |
| latitud | BigDecimal | Latitud de la coordenada |
| longitud | BigDecimal | Longitud de la coordenada |

> El campo `fecha` se asigna automaticamente en el servidor al momento de publicar el mensaje.

### Response

- **200 OK**: `"Coordenada GPS enviada correctamente"`
- **500 Internal Server Error**: `"Error al enviar coordenada GPS"`

## Configuracion RabbitMQ

| Propiedad | Valor |
|-----------|-------|
| Queue | `gps.coordenada.queue` |
| Exchange | `gps.exchange` (Topic) |
| Routing Key | `gps.coordenada` |
| Host | `rabbitmq` |
| Puerto | `5672` |

## Estructura del Proyecto

```
src/main/java/com/musabeli/gps_producer/
├── GpsProducerApplication.java       # Clase principal
├── config/
│   └── RabbitMQConfig.java           # Configuracion de colas y exchange
├── controllers/
│   └── GPSController.java            # Endpoint REST
├── dto/
│   └── CoordenadaDTO.java            # Objeto de transferencia de datos
└── services/
    └── GPSProducerService.java       # Logica de publicacion a RabbitMQ
```

## Ejecucion Local

### Prerrequisitos

- Java 21
- Maven 3.9+
- RabbitMQ ejecutandose en `localhost:5672`

### Compilar y ejecutar

```bash
mvn clean package
java -jar target/gps-producer-0.0.1-SNAPSHOT.jar
```

El servicio estara disponible en `http://localhost:8081`.

## Ejecucion con Docker

### Construir imagen

```bash
docker build -t gps-producer .
```

### Ejecutar con Docker Compose

```bash
docker compose up -d
```

> Requiere que la red `app-network` exista previamente:
> ```bash
> docker network create app-network
> ```

## Ejemplo de Uso

```bash
curl -X POST http://localhost:8081/api/gps/coordenadas \
  -H "Content-Type: application/json" \
  -d '{"patente": "BCDF56", "latitud": -33.4489, "longitud": -70.6693}'
```
