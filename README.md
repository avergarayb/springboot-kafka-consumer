# Spring Boot Kafka Consumer

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://openjdk.java.net/projects/jdk/17/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.12-green.svg)](https://spring.io/projects/spring-boot)
[![Apache Kafka](https://img.shields.io/badge/Apache%20Kafka-3.x-blue.svg)](https://kafka.apache.org/)
[![Maven](https://img.shields.io/badge/Maven-3.x-red.svg)](https://maven.apache.org/)

A sophisticated Spring Boot application demonstrating advanced Kafka consumer implementation with multiple listeners, partition handling, and consumer group management.

## 🚀 Features

- **Multiple Kafka Listeners**: Three different listeners with distinct configurations
- **Partition Management**: Specific partition assignment for load balancing
- **Consumer Groups**: Multiple consumer groups for different processing scenarios
- **Spring Kafka Integration**: Advanced Spring Kafka configuration
- **Docker Support**: Ready-to-run with Docker Compose
- **Comprehensive Logging**: Detailed logging with Log4j2
- **Scalable Architecture**: Designed for high-throughput message consumption

## 🛠️ Technology Stack

- **Java 17**: Latest LTS version for optimal performance
- **Spring Boot 3.3.12**: Modern Spring framework with enhanced features
- **Spring Kafka**: Official Kafka integration for Spring applications
- **Apache Kafka**: Distributed streaming platform
- **Log4j2**: Advanced logging framework
- **Maven**: Dependency management and build tool
- **Docker**: Containerization for easy deployment

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker and Docker Compose
- Apache Kafka (provided via Docker Compose)

## 🚀 Quick Start

### 1. Clone the Repository
```bash
git clone <your-repository-url>
cd springboot-kafka-consumer
```

### 2. Start Kafka Infrastructure
```bash
docker-compose up -d
```

This will start:
- Apache Kafka broker on port 9092
- Zookeeper on port 2181
- Kafdrop (Kafka UI) on port 19000

### 3. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Monitor Message Consumption
Check the application logs to see messages being consumed from the Kafka topic.

## 📖 Consumer Configuration

### Listener 1 - Partition 0
```java
@KafkaListener(groupId = "group-1",
        topicPartitions = @TopicPartition(topic = "str-topic", partitions = {"0"}),
        containerFactory = "validMessageContainerFactory")
```
- **Group**: `group-1`
- **Partition**: `0`
- **Purpose**: Dedicated partition processing

### Listener 2 - Partition 1
```java
@KafkaListener(groupId = "group-1",
        topicPartitions = @TopicPartition(topic = "str-topic", partitions = {"1"}),
        containerFactory = "validMessageContainerFactory")
```
- **Group**: `group-1`
- **Partition**: `1`
- **Purpose**: Parallel partition processing

### Listener 3 - All Partitions
```java
@KafkaListener(groupId = "group-2", topics = "str-topic", 
        containerFactory = "validMessageContainerFactory")
```
- **Group**: `group-2`
- **Partitions**: All available partitions
- **Purpose**: Backup consumer for all messages

## 🏗️ Project Structure

```
src/main/java/com/sendtrust/backend/
├── config/
│   └── StringConsumerConfig.java      # Consumer configuration
├── listeners/
│   └── strConsumerListener.java       # Kafka message listeners
└── StrConsumerApplication.java        # Main application class
```

## ⚙️ Configuration

The application uses the following Kafka configuration:

- **Topic**: `str-topic`
- **Bootstrap Servers**: `localhost:9092`
- **Consumer Groups**: `group-1`, `group-2`
- **Partitions**: `0`, `1` (assigned to specific listeners)
- **Container Factory**: `validMessageContainerFactory`

## 🔧 Development

### Building the Application
```bash
mvn clean compile
```

### Running Tests
```bash
mvn test
```

### Creating JAR
```bash
mvn clean package
```

## 📊 Monitoring and Testing

### 1. Access Kafdrop UI
Visit `http://localhost:19000` to:
- Monitor Kafka topics and partitions
- View consumer groups and their status
- Inspect message flow in real-time
- Analyze message content and offsets

### 2. Send Test Messages
Use the producer application or Kafka CLI to send messages:

```bash
# Using the producer application
curl --location 'http://localhost:8080/api/v1/producer' \
--header 'Content-Type: application/json' \
--data '"Test message for consumer"'

# Using Kafka CLI (if available)
kafka-console-producer --broker-list localhost:9092 --topic str-topic
```

### 3. Monitor Consumer Logs
Watch the application logs to see message processing:

```bash
# In the consumer application logs, you'll see:
# LISTENER1 ::: Procesando mensaje en el consumidor: Test message
# LISTENER2 ::: Procesando mensaje en el consumidor: Test message  
# LISTENER3 ::: Procesando mensaje en el consumidor: Test message
```

## 🎯 Advanced Features

### Partition Assignment Strategy
- **Listener 1 & 2**: Specific partition assignment for load balancing
- **Listener 3**: Consumes from all partitions as backup

### Consumer Group Management
- **Group-1**: Two listeners sharing the same group for partition-specific processing
- **Group-2**: Independent consumer group for comprehensive message processing

### Error Handling
- Comprehensive error handling in consumer configuration
- Automatic retry mechanisms
- Dead letter queue support (configurable)

## 🔍 Debugging

### Enable Debug Logging
Add to `application.yml`:
```yaml
logging:
  level:
    org.apache.kafka: DEBUG
    com.sendtrust.backend: DEBUG
```

### Monitor Consumer Metrics
The application exposes metrics for:
- Messages consumed per second
- Consumer lag
- Processing time
- Error rates

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

---

# Spring Boot Kafka Consumer

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://openjdk.java.net/projects/jdk/17/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.12-green.svg)](https://spring.io/projects/spring-boot)
[![Apache Kafka](https://img.shields.io/badge/Apache%20Kafka-3.x-blue.svg)](https://kafka.apache.org/)
[![Maven](https://img.shields.io/badge/Maven-3.x-red.svg)](https://maven.apache.org/)

Una aplicación sofisticada de Spring Boot que demuestra la implementación avanzada de un consumidor Kafka con múltiples listeners, manejo de particiones y gestión de grupos de consumidores.

## 🚀 Características

- **Múltiples Listeners Kafka**: Tres listeners diferentes con configuraciones distintas
- **Gestión de Particiones**: Asignación específica de particiones para balanceo de carga
- **Grupos de Consumidores**: Múltiples grupos de consumidores para diferentes escenarios de procesamiento
- **Integración Spring Kafka**: Configuración avanzada de Spring Kafka
- **Soporte Docker**: Listo para ejecutar con Docker Compose
- **Logging Integral**: Logging detallado con Log4j2
- **Arquitectura Escalable**: Diseñada para consumo de mensajes de alto rendimiento

## 🛠️ Stack Tecnológico

- **Java 17**: Última versión LTS para rendimiento óptimo
- **Spring Boot 3.3.12**: Framework Spring moderno con características mejoradas
- **Spring Kafka**: Integración oficial de Kafka para aplicaciones Spring
- **Apache Kafka**: Plataforma de streaming distribuida
- **Log4j2**: Framework de logging avanzado
- **Maven**: Gestión de dependencias y herramienta de construcción
- **Docker**: Containerización para despliegue fácil

## 📋 Prerrequisitos

- Java 17 o superior
- Maven 3.6+
- Docker y Docker Compose
- Apache Kafka (proporcionado vía Docker Compose)

## 🚀 Inicio Rápido

### 1. Clonar el Repositorio
```bash
git clone <url-de-tu-repositorio>
cd springboot-kafka-consumer
```

### 2. Iniciar Infraestructura Kafka
```bash
docker-compose up -d
```

Esto iniciará:
- Broker Apache Kafka en puerto 9092
- Zookeeper en puerto 2181
- Kafdrop (UI de Kafka) en puerto 19000

### 3. Ejecutar la Aplicación
```bash
mvn spring-boot:run
```

La aplicación se iniciará en `http://localhost:8080`

### 4. Monitorear Consumo de Mensajes
Revisa los logs de la aplicación para ver los mensajes siendo consumidos del tópico Kafka.

## 📖 Configuración del Consumidor

### Listener 1 - Partición 0
```java
@KafkaListener(groupId = "group-1",
        topicPartitions = @TopicPartition(topic = "str-topic", partitions = {"0"}),
        containerFactory = "validMessageContainerFactory")
```
- **Grupo**: `group-1`
- **Partición**: `0`
- **Propósito**: Procesamiento dedicado de partición

### Listener 2 - Partición 1
```java
@KafkaListener(groupId = "group-1",
        topicPartitions = @TopicPartition(topic = "str-topic", partitions = {"1"}),
        containerFactory = "validMessageContainerFactory")
```
- **Grupo**: `group-1`
- **Partición**: `1`
- **Propósito**: Procesamiento paralelo de partición

### Listener 3 - Todas las Particiones
```java
@KafkaListener(groupId = "group-2", topics = "str-topic", 
        containerFactory = "validMessageContainerFactory")
```
- **Grupo**: `group-2`
- **Particiones**: Todas las particiones disponibles
- **Propósito**: Consumidor de respaldo para todos los mensajes

## 🏗️ Estructura del Proyecto

```
src/main/java/com/sendtrust/backend/
├── config/
│   └── StringConsumerConfig.java      # Configuración del consumidor
├── listeners/
│   └── strConsumerListener.java       # Listeners de mensajes Kafka
└── StrConsumerApplication.java        # Clase principal de la aplicación
```

## ⚙️ Configuración

La aplicación utiliza la siguiente configuración de Kafka:

- **Tópico**: `str-topic`
- **Servidores Bootstrap**: `localhost:9092`
- **Grupos de Consumidores**: `group-1`, `group-2`
- **Particiones**: `0`, `1` (asignadas a listeners específicos)
- **Fábrica de Contenedores**: `validMessageContainerFactory`

## 🔧 Desarrollo

### Construir la Aplicación
```bash
mvn clean compile
```

### Ejecutar Pruebas
```bash
mvn test
```

### Crear JAR
```bash
mvn clean package
```

## 📊 Monitoreo y Pruebas

### 1. Acceder a la UI de Kafdrop
Visita `http://localhost:19000` para:
- Monitorear tópicos y particiones de Kafka
- Ver grupos de consumidores y su estado
- Inspeccionar flujo de mensajes en tiempo real
- Analizar contenido de mensajes y offsets

### 2. Enviar Mensajes de Prueba
Usa la aplicación productora o Kafka CLI para enviar mensajes:

```bash
# Usando la aplicación productora
curl --location 'http://localhost:8080/api/v1/producer' \
--header 'Content-Type: application/json' \
--data '"Mensaje de prueba para el consumidor"'

# Usando Kafka CLI (si está disponible)
kafka-console-producer --broker-list localhost:9092 --topic str-topic
```

### 3. Monitorear Logs del Consumidor
Observa los logs de la aplicación para ver el procesamiento de mensajes:

```bash
# En los logs de la aplicación consumidora, verás:
# LISTENER1 ::: Procesando mensaje en el consumidor: Mensaje de prueba
# LISTENER2 ::: Procesando mensaje en el consumidor: Mensaje de prueba  
# LISTENER3 ::: Procesando mensaje en el consumidor: Mensaje de prueba
```

## 🎯 Características Avanzadas

### Estrategia de Asignación de Particiones
- **Listener 1 & 2**: Asignación específica de particiones para balanceo de carga
- **Listener 3**: Consume de todas las particiones como respaldo

### Gestión de Grupos de Consumidores
- **Group-1**: Dos listeners compartiendo el mismo grupo para procesamiento específico de particiones
- **Group-2**: Grupo de consumidores independiente para procesamiento integral de mensajes

### Manejo de Errores
- Manejo integral de errores en la configuración del consumidor
- Mecanismos de reintento automático
- Soporte para cola de mensajes muertos (configurable)

## 🔍 Depuración

### Habilitar Logging de Debug
Agrega a `application.yml`:
```yaml
logging:
  level:
    org.apache.kafka: DEBUG
    com.sendtrust.backend: DEBUG
```

### Monitorear Métricas del Consumidor
La aplicación expone métricas para:
- Mensajes consumidos por segundo
- Lag del consumidor
- Tiempo de procesamiento
- Tasas de error

## 🤝 Contribuir

1. Haz fork del repositorio
2. Crea una rama de características (`git checkout -b feature/caracteristica-increible`)
3. Haz commit de tus cambios (`git commit -m 'Agregar característica increíble'`)
4. Haz push a la rama (`git push origin feature/caracteristica-increible`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto está licenciado bajo la Licencia MIT - ver el archivo [LICENSE](LICENSE) para más detalles.
