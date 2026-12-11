# Sistema de Biblioteca

Sistema de gestión de biblioteca desarrollado con Java y Spring Boot, integrado con un bot de Telegram y dos servicios REST independientes. Permite consultar y registrar autores y libros, así como calcular multas diarias según la sección del libro.

## Arquitectura del proyecto

El proyecto está dividido en tres componentes:

1. **Bot de Telegram:** permite interactuar con el sistema mediante comandos. Se ejecuta localmente.
2. **Servicio principal:** administra autores y libros, y se conecta a la base de datos MySQL.
3. **Servicio auxiliar:** calcula las multas diarias y totales según la sección del libro y los días de retraso.

### Estructura del repositorio

```text
biblioteca/
├── bot-telegram/
│   ├── src/
│   ├── pom.xml
│   ├── token.txt
│   └── credenciales.txt
│
├── servicio-principal/
│   ├── src/
│   ├── pom.xml
│   └── mvnw
│
├── servicio-auxiliar/
│   ├── src/
│   ├── pom.xml
│   └── mvnw
│
├── .gitignore
└── README.md
```

## Servicios desplegados

Los dos servicios REST están desplegados en Railway.

| Servicio           | URL                                                                                                                    |
| ------------------ | ---------------------------------------------------------------------------------------------------------------------- |
| Servicio principal | [https://noble-radiance-production-bb1f7b82.up.railway.app](https://noble-radiance-production-bb1f7b82.up.railway.app) |
| Servicio auxiliar  | [https://biblioteca-production-02b959e4.up.railway.app](https://biblioteca-production-02b959e4.up.railway.app)         |

**Bot de Telegram:** [@prueba_4a_danielabot](https://t.me/prueba_4a_danielabot)

## Servicio principal

El servicio principal administra la información de libros y autores mediante una base de datos MySQL.

### Endpoints de autores

| Método | Endpoint              | Descripción                      | Autenticación |
| ------ | --------------------- | -------------------------------- | ------------- |
| GET    | `/authors`            | Consultar todos los autores      | No            |
| POST   | `/authors`            | Registrar un autor               | Sí            |
| GET    | `/authors/{id}/books` | Consultar los libros de un autor | No            |

### Endpoints de libros

| Método | Endpoint      | Descripción                | Autenticación |
| ------ | ------------- | -------------------------- | ------------- |
| GET    | `/books`      | Consultar todos los libros | No            |
| GET    | `/books/{id}` | Consultar un libro por ID  | No            |
| POST   | `/books`      | Registrar un libro         | Sí            |

### Seguridad

El servicio principal utiliza autenticación HTTP Basic mediante Spring Security.

- Las solicitudes GET son públicas.
- Las solicitudes POST requieren autenticación.
- Las solicitudes sin credenciales o con credenciales incorrectas reciben una respuesta `401 Unauthorized`.
- Las solicitudes POST exitosas devuelven `201 Created`.

Las credenciales se configuran mediante variables de entorno:

- `AUTH_USERNAME`: \_daniglz
- `AUTH_PASSWORD`: Dani301295

## Servicio auxiliar

El servicio auxiliar realiza el cálculo de multas de acuerdo con la sección del libro y los días de retraso.

### Endpoint

| Método | Endpoint           | Descripción                   |
| ------ | ------------------ | ----------------------------- |
| POST   | `/fines/calculate` | Calcular la multa de un libro |

### Ejemplo de solicitud

```json
{
    "section": "INFANTIL",
    "daysLate": 3
}
```

### Ejemplo de respuesta

```json
{
    "section": "INFANTIL",
    "daysLate": 3,
    "finePerDay": 4,
    "totalFine": 12
}
```

### Tarifas de multas

Las tarifas diarias establecidas para cada sección son:

| Sección    | Multa por día |
| ---------- | ------------: |
| INFANTIL   |            $4 |
| LITERATURA |            $5 |
| JUVENIL    |            $8 |
| TECNOLOGIA |           $10 |

El cálculo de la multa total se realiza multiplicando la tarifa diaria por los días de retraso.

## Configuración y ejecución

### 1. Requisitos

- Java 21.
- IntelliJ IDEA.
- Maven.
- Una cuenta de Telegram y un bot creado mediante BotFather.
- Los servicios desplegados y la base de datos configurada en Railway.

### 2. Configurar el bot de Telegram

Dentro de la carpeta `bot-telegram`, crear los siguientes archivos:

**token.txt**

Contiene el token proporcionado por BotFather.

**credenciales.txt**

Contiene las credenciales Basic Auth del servicio principal con el siguiente formato:

```text
usuario:contraseña
```

No se deben compartir ni subir estos archivos al repositorio.

### 3. Ejecutar el bot

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir el módulo `bot-telegram`.
3. Verificar que `ClienteApi.java` utilice la URL pública del servicio principal.
4. Ejecutar la clase principal del bot.
5. Esperar el mensaje de confirmación en la consola.

El bot se ejecuta localmente y realiza las solicitudes HTTP hacia el servicio principal desplegado en Railway.

### 4. Configuración del servicio principal

El servicio principal necesita las siguientes variables de entorno:

| Variable        | Descripción                       |
| --------------- | --------------------------------- |
| `DB_URL`        | URL JDBC de conexión a MySQL      |
| `DB_USERNAME`   | Usuario de MySQL                  |
| `DB_PASSWORD`   | Contraseña de MySQL               |
| `AUTH_USERNAME` | Usuario de autenticación          |
| `AUTH_PASSWORD` | Contraseña de autenticación       |
| `AUX_API_URL`   | URL pública del servicio auxiliar |

### 5. Configuración del servicio auxiliar

El servicio auxiliar no requiere conexión a MySQL. Su configuración de puerto utiliza la variable `PORT` proporcionada por Railway, con un puerto local predeterminado de `8081`.

## Comandos del bot de Telegram

| Comando             | Descripción                      |
| ------------------- | -------------------------------- |
| `/books`            | Consultar todos los libros       |
| `/authors`          | Consultar todos los autores      |
| `/book {id}`        | Buscar un libro por ID           |
| `/authorbooks {id}` | Consultar los libros de un autor |
| `/registerbook`     | Registrar un libro               |
| `/registerauthor`   | Registrar un autor               |
