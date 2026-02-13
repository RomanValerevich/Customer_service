# Customer Service

REST API для управления клиентами и их контактами.

## Технологии

- Java 17
- Spring Boot
- Spring Web (WebMVC)
- Spring Data JPA (Hibernate)
- PostgreSQL
- OpenAPI (Swagger UI)
- Docker / docker-compose

## Как запустить через Docker

1. Создай/отредактируй `.env` (пример уже есть в проекте).
2. Запусти:

```bash
docker compose up --build
```

Приложение:

- Базовый URL API: `http://localhost:${APP_PORT}/api`
- Swagger UI: `http://localhost:${APP_PORT}/swagger-ui.html`

## Пошаговый пример

Ниже пример через Postman.

1. Создай контакт:

- **Method**: `POST`
- **URL**: `http://localhost:${APP_PORT}/api/contacts`
- **Headers**:
  - `Content-Type: application/json`
- **Body**: `raw` -> `JSON`

```json
{
  "phone": "+79990000000",
  "email": "user@example.com"
}
```

Ожидаемый ответ (пример):

```json
{
  "id": 1,
  "phone": "+79990000000",
  "email": "user@example.com"
}
```

2. Создай клиента и привяжи контакт по `contactId`:

- **Method**: `POST`
- **URL**: `http://localhost:${APP_PORT}/api/clients`
- **Headers**:
  - `Content-Type: application/json`
- **Body**: `raw` -> `JSON`

```json
{
  "name": "Ivan",
  "lastName": "Ivanov",
  "contactId": 1
}
```

3. Проверь, что данные сохранились:

- **Список контактов**: `GET http://localhost:${APP_PORT}/api/contacts`
- **Список клиентов**: `GET http://localhost:${APP_PORT}/api/clients`
- **Клиент по id**: `GET http://localhost:${APP_PORT}/api/clients/1`

## Пример через Swagger UI

1. Открой Swagger UI:

`http://localhost:${APP_PORT}/swagger-ui.html`

2. В Swagger UI выбери, например, `POST /api/contacts`.

3. Нажми `Try it out`.

4. Вставь JSON в поле запроса и нажми `Execute`:

```json
{
  "phone": "+79990000000",
  "email": "user@example.com"
}
```

5. Swagger покажет:

- **Request URL**
- **Response code**
- **Response body**

## API

### Contacts

- `GET /api/contacts`
- `GET /api/contacts/{id}`
- `POST /api/contacts`
- `PUT /api/contacts/{id}`
- `DELETE /api/contacts/{id}`

### Clients

- `GET /api/clients`
- `GET /api/clients/{id}`
- `POST /api/clients`
- `PUT /api/clients/{id}`
- `DELETE /api/clients/{id}`

## Примечания

- `Client` может (опционально) ссылаться на `Contact` через `contact_id`.
- Ошибки валидации возвращают `400` с деталями.
- Если сущность не найдена, возвращается `404`.
- Конфликты (например, дубликат email) возвращают `409`.
