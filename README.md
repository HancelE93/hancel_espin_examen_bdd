# Parte 2 - Spring Boot API REST, Hibernate & JPA (CRUD)

## Video Explicativo

[Link video parte 2](https://drive.google.com/file/d/1kYCPEA0R8UQ0muUN7i6OJNH-KNC4jEFg/view?usp=sharing "videoParte2")
 

# Parte 3 - Mantenimiento y Extensibilidad

## Archivos modificados

### Vuelo.java
Se agregó el nuevo atributo `destino` solicitado en el requerimiento, junto con su mapeo JPA y sus métodos getter y setter.

### VueloService.java
Se modificó la lógica de actualización para incluir el campo `destino` al momento de actualizar un vuelo.

### VueloController.java
No fue necesario modificar la lógica del controlador, ya que el `@RequestBody` recibe automáticamente el nuevo campo `destino` enviado desde POSTMAN.

## Cambios aplicados según el requerimiento
- Se añadió el campo destino en la base de datos.
- Se adaptó la entidad Java para manejar el nuevo atributo.
- Se validó el envío del nuevo campo desde POSTMAN mediante JSON.

## Script SQL utilizado

```sql
ALTER TABLE vuelos 
ADD COLUMN destino VARCHAR(100);