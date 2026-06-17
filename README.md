# TP — Comparable, Comparator y polimorfismo en acción

Proyecto completo del trabajo práctico de **Programación III — Paradigma Orientado a Objetos**.
## Integrantes

* Martin Francisco - EISI1534 - ISI - 46.788.188
* Avila Wara - EISI1510 - ISI - 46.870.396
* Peralta Lautaro - EISI1589 - ISI - 46.788.963
* Nuñez Castelli Santiago - EISI1587 - ISI - 47.242.651
## Tecnologías

- Java 21
- Spring Boot 3.4.5
- Maven
- Spring Web
- JUnit 5

No se utiliza base de datos. Los 10 estudiantes se cargan en memoria mediante `@PostConstruct`.

## Qué incluye

- Ejercicio 1: ejemplo separado que reproduce el error de compilación de `Collections.sort()`.
- Ejercicios 2 y 3: implementación y análisis de `Comparable<Estudiante>`.
- Ejercicios 4 y 5: comparators con lambda, method references, `thenComparing()` y `reversed()`.
- Ejercicio 6: demostración y tests del overflow producido por la resta.
- Ejercicios 7, 8 y 9: API REST, patrón Strategy mediante un `Map` y manejo HTTP 400.
- Ejercicio 10 opcional, opción B: cuatro tests parametrizados con `@CsvSource`.
- `RESPUESTAS.md` con las cinco respuestas conceptuales.
- Historial Git incremental, con al menos un commit por cada parte del TP.

## Estructura principal

```text
src/main/java/ar/edu/unlar/prog3/tpcomparablecomparator/
├── comparator/     Comparators de los ejercicios 4 y 5
├── controller/     Endpoint REST y manejador de excepciones
├── demo/           Main ejecutables para observar los ordenamientos
├── dto/            Cuerpos JSON de error
├── exception/      Excepciones de parámetros inválidos
├── model/          Clase Estudiante
├── repository/     Repositorio en memoria
├── service/        Selección polimórfica de estrategias
└── util/           Datos de prueba
```

El código que intencionalmente no compila se encuentra en:

```text
documentacion/ejercicio1/
```

Los archivos tienen extensión `.java.txt` para que Maven no intente compilarlos junto con el proyecto final.

## Ejecutar la aplicación

Desde la carpeta raíz:

```bash
mvn spring-boot:run
```

La API queda disponible en:

```text
http://localhost:8080/api/estudiantes
```

## Endpoint

```http
GET /api/estudiantes?sortBy=promedio&order=asc
```

Valores aceptados:

- `sortBy`: `promedio`, `edad`, `nombre`, `materiasAprobadas`, `legajo`.
- `order`: `asc`, `desc`.
- Valores por defecto: `sortBy=promedio` y `order=asc`.

En todos los criterios, los empates se resuelven de manera estable mediante el legajo ascendente.

## Pruebas manuales sugeridas

```text
http://localhost:8080/api/estudiantes?sortBy=promedio&order=desc
http://localhost:8080/api/estudiantes?sortBy=edad&order=asc
http://localhost:8080/api/estudiantes?sortBy=materiasAprobadas&order=desc
http://localhost:8080/api/estudiantes?sortBy=nombre&order=asc
```

Prueba del manejo de errores:

```text
http://localhost:8080/api/estudiantes?sortBy=colorFavorito
```

Respuesta esperada, con estado **HTTP 400 Bad Request**:

```json
{
  "error": "Criterio de ordenamiento no válido",
  "criterioRecibido": "colorFavorito",
  "criteriosAceptados": [
    "promedio",
    "edad",
    "nombre",
    "materiasAprobadas",
    "legajo"
  ]
}
```

## Ejecutar los tests

```bash
mvn test
```

## Ejecutar los `main` demostrativos

Desde el IDE se pueden ejecutar directamente:

- `DemoOrdenNatural`: muestra la lista antes y después de aplicar `Comparable`.
- `DemoComparators`: muestra todos los criterios de los ejercicios 4 y 5 y el caso de overflow.

## Commits incluidos

Para revisar el historial:

```bash
git log --oneline --reverse
```
