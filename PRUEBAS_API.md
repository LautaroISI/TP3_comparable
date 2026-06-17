# Pruebas de la API

## 1. Promedio descendente

```http
GET /api/estudiantes?sortBy=promedio&order=desc
```

Los primeros elementos deben ser:

1. `LU-2024-004` — Camila Torres — 9.1
2. `LU-2024-005` — Lucas González — 9.1
3. `LU-2024-008` — Florencia Ríos — 8.9

El empate de promedio entre Camila y Lucas se resuelve por legajo ascendente.

## 2. Edad ascendente

```http
GET /api/estudiantes?sortBy=edad&order=asc
```

El primer elemento debe ser `LU-2024-006`, Agustina López, con 19 años.

## 3. Materias aprobadas descendente

```http
GET /api/estudiantes?sortBy=materiasAprobadas&order=desc
```

Los dos primeros deben ser `LU-2024-004` y `LU-2024-005`, ambos con 24 materias aprobadas y ordenados por legajo.

## 4. Criterio inválido

```http
GET /api/estudiantes?sortBy=inventado
```

Debe devolver estado HTTP 400 y un JSON descriptivo con el criterio recibido y los criterios aceptados.
