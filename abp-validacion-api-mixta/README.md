# Proyecto ABP: Validación de API (Mixta: ReqRes + JSONPlaceholder)

Automatización de endpoints públicos con **REST Assured + JUnit 5**.

## 🔗 APIs
- **ReqRes**: `https://reqres.in` (usada aquí para GET estable)
- **JSONPlaceholder**: `https://jsonplaceholder.typicode.com` (usada para CRUD simulado: POST/PUT/DELETE)

> Nota: Algunas operaciones de escritura en ReqRes pueden responder 401 en ciertas redes. Para asegurar un portafolio 100% funcional, el CRUD se valida contra JSONPlaceholder, que acepta operaciones "fake" y responde con 201/200.

## ▶️ Ejecutar pruebas
```bash
mvn clean test
# (opcional) generar reporte HTML agregado
mvn surefire-report:report
```
Reportes:
- `target/surefire-reports/` (por clase)
- `target/site/surefire-report.html` (resumen HTML)

## 🧪 Casos cubiertos
- **ReqResGetTest** → GET `/api/users?page=2`
- **JsonPlaceholderCrudTest** →
  - POST `/posts` → 201
  - PUT `/posts/1` → 200
  - DELETE `/posts/1` → 200/204 (acepta ambos)

## 🗂 Estructura
```
src/test/java/com/portfolio/api/ReqResGetTest.java
src/test/java/com/portfolio/api/JsonPlaceholderCrudTest.java
postman/                      # coloca aquí la colección exportada .json
evidencias/                   # coloca aquí capturas y reportes
pom.xml
```

## ✅ Requisitos
- Java 17+ (funciona con JDK 24)
- Maven 3.8+
- Internet
