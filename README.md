# Pathfinder

Servicio de grafos que calcula el camino mas corto y su peso con el algoritmo de Dijkstra
(proyecto base: ulpgcjj/pathfinder).

## Integracion continua

El workflow `.github/workflows/ci.yml` tiene tres jobs:

| Job | Que hace |
|---|---|
| `archetype` | Comprueba el `pom.xml` y publica las coordenadas Maven como outputs |
| `build` | Compila, prueba y empaqueta en Ubuntu 22.04 y Windows 2022; guarda el JAR y el reporte de JaCoCo |
| `coverage-check` | Descarga el reporte y exige al menos un 80 % de cobertura de lineas |

Para reproducirlo en local: `mvn clean verify` (JDK 21) y abrir `target/site/jacoco/index.html`.
