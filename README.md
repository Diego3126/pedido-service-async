<div align="center">

# 📦 pedido-service-async

**Microservicio que recibe pedidos de forma asíncrona con Spring Boot y RabbitMQ.**

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![RabbitMQ](https://img.shields.io/badge/RabbitMQ-AMQP-FF6600?style=for-the-badge&logo=rabbitmq&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-wrapper-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

[Cómo funciona](#-cómo-funciona) •
[Instalación](#-instalación) •
[Probar](#-probar-el-envío-de-un-pedido) •
[Endpoints](#-endpoints)

</div>

---

## 📖 Sobre el proyecto

Este servicio es el **consumidor** en una comunicación por mensajería: escucha la cola `pedidoQueue` y, cuando llega una lista de productos en formato JSON, la muestra en consola. Quien envía el mensaje no necesita esperar a que el pedido se procese.

## 🔄 Cómo funciona

```mermaid
flowchart LR
    P[📤 Productor] -->|pedido.key| E{{productoExchange<br/>direct}}
    E --> Q[(pedidoQueue)]
    Q --> C[📥 PedidoConsumer]
    C --> L[🖥️ Consola]
```

| Elemento | Valor |
|---|---|
| Exchange (`direct`) | `productoExchange` |
| Cola | `pedidoQueue` |
| Routing key | `pedido.key` |
| Formato del mensaje | JSON (`Jackson2JsonMessageConverter`) |

> [!NOTE]
> El productor es [producto-service-async](https://github.com/Diego3126/producto-service-async). También puedes simularlo como se explica en [Probar el envío de un pedido](#-probar-el-envío-de-un-pedido).

## 📂 Estructura

```
src/main/
├── java/com/denkitronik/pedido_service_async/
│   ├── PedidoServiceAsyncApplication.java   # Arranque
│   ├── RabbitMQConfig.java                  # Exchange, cola y binding
│   ├── PedidoConsumer.java                  # Escucha la cola
│   ├── PedidoController.java                # Endpoints HTTP
│   └── ProductoDTO.java                     # id, nombre, precio
└── resources/
    └── application.yml                      # Puerto y conexión a RabbitMQ
```

## 🚀 Instalación

### Requisitos

- JDK 17 o superior
- Docker (o una instalación local de RabbitMQ)

### 1. Clonar

```bash
git clone https://github.com/Diego3126/pedido-service-async.git
cd pedido-service-async
```

### 2. Levantar RabbitMQ

```bash
docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 -e RABBITMQ_DEFAULT_USER=user -e RABBITMQ_DEFAULT_PASS=password rabbitmq:3-management
```

Las credenciales coinciden con las de `application.yml` y son solo para desarrollo local.

### 3. Ejecutar el servicio

```bash
# Linux / macOS
sh mvnw spring-boot:run -Dmaven.test.skip=true

# Windows
.\mvnw.cmd spring-boot:run "-Dmaven.test.skip=true"
```

El servicio queda disponible en `http://localhost:8082`.

## 🧪 Probar el envío de un pedido

1. Abre el panel de RabbitMQ en http://localhost:15672 (`user` / `password`).
2. Entra en **Exchanges → productoExchange → Publish message**.
3. Completa:
   - **Routing key:** `pedido.key`
   - **Properties:** `content_type` = `application/json`
   - **Payload:**

```json
[
  { "id": 1, "nombre": "Hamburguesa", "precio": 18000 },
  { "id": 2, "nombre": "Limonada", "precio": 6000 }
]
```

4. Pulsa **Publish message**. En la consola del servicio debe aparecer:

```text
=== PEDIDO RECIBIDO ===
Cantidad de productos: 2
 - Hamburguesa: $18000.0
 - Limonada: $6000.0
Total productos: 2
=======================
```

## 🔌 Endpoints

| Método | Ruta | Respuesta |
|---|---|---|
| `GET` | `/pedidos/status` | Confirma que el servicio está funcionando |
| `GET` | `/pedidos/crear` | Mensaje informativo (no publica nada en la cola) |

## 👤 Autor

<div align="center">

[<img src="https://github.com/Diego3126.png" width="90"/><br/>**Diego3126**](https://github.com/Diego3126)

</div>
