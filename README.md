# Proyecto Base Implementando Clean Architecture


# Arquitectura

![Clean Architecture](https://miro.medium.com/max/1400/1*ZdlHz8B0-qu9Y-QO3AXR_w.png)

# Challenge Backend - Spring Boot

Requisitos: Java 17, Gradle, Docker, Docker Compose

## Qué incluye

- franchise-service (Spring Boot) - `http://localhost:8080`
    - CRUD franchise
    - MondoDB database

## Ejecutar con Docker
Compilar: `./gradlew clean build -x test`
```bash
docker-compose up --build
```

## Peticiones de ejemplo
1. Crear una franquicia:
```bash
curl --location --request POST 'http://localhost:8080/api/franchises' \
--header 'Content-Type: application/json' \
--data-raw '{
        "name": "Franquicia A",
        "owner": "Felipe",
        "country": "Colombia"
      }'
```
2. Agregar una sucursal a una franquicia:
```bash
curl --location --request POST 'http://localhost:8080/api/franchises/6920c68692d368d299629dec/branches' \
--header 'Content-Type: application/json' \
--data-raw '{
        "name": "Sucursal Norte",
        "city": "Bogotá"
      }'
```
3. Agregar un producto a una sucursal:
```bash
curl -X POST "http://localhost:8080/api/franchises/123/branches/456/products" \
  -H "Content-Type: application/json" \
  -d '{
        "name": "Coca Cola",
        "price": 4500,
        "stock": 50
      }'
```
4. Eliminar un producto:
```bash
curl -X DELETE "http://localhost:8080/api/franchises/123/branches/456/products/789"
```
5. Actualizar stock de un producto:
```bash
curl -X PATCH "http://localhost:8080/franchises/123/branches/456/products/789/stock?stock=100"
```
6. Obtener productos con máximo stock:
```bash
curl -X GET "http://localhost:8080/franchises/123/products/max-stock"
```
7. Actualizar nombre de la franquicia:
```bash
curl -X PATCH "http://localhost:8080/franchises/123?name=Franquicia+Renovada"
```
8. Actualizar nombre de una sucursal :
```bash
curl -X PATCH "http://localhost:8080/franchises/123/branches/456?name=Sucursal+Centro"
```
9. Actualizar nombre de un producto :
```bash
curl -X PATCH "http://localhost:8080/franchises/123/branches/456/products/789?name=Pepsi"
```

## Features swagger
- Swagger UI for Spring Boot: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON en http://localhost:8080/v3/api-docs

## Ejecutar tests localmente
- Spring Boot (Gradle): `./gradlew test`
