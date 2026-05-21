# 🏦 Examen Técnico

## 📌 Descripción del problema

Desarrollar un servicio REST en **Java 21** con **Spring Boot** y **Spring Cloud OpenFeign** que consuma tres APIs externas:

1. **Rating simple** → devuelve lista de proveedores con puntuación.
2. **Rating anidado** → devuelve estructura `rate → rating → valorRate`.
3. **Stock** → devuelve información de productos financieros (valor, nombre, cantidad, fecha).

El endpoint agregado debe combinar estos datos y exponerlos en un único JSON con dos campos:

- `proveedor1`: objeto con `proveedor` (del rating simple) y `valorRate` (del rating anidado).
- `proveedorB`: objeto con `valor`, `nombreProducto`, `cantidad`, `fecha` (del stock).

---
