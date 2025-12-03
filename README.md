# Gestor de Laboratorio - Proyecto (NetBeans / Maven)

Este proyecto es un **esqueleto completo** para el Proyecto Final de Diseño de Patrones.
Está pensado para abrirse con **NetBeans** (importar proyecto Maven) o con cualquier IDE que soporte Maven.

## Características
- Java 17
- Maven
- H2 embebida (JDBC)
- Patrón aplicados: Builder, Factory, Strategy, Observer (EventBus), Adapter
- Pruebas: JUnit 5 + Mockito
- UI simple con Swing (puede abrirse y usarse en NetBeans)

## Cómo correr
1. Importar el proyecto en NetBeans como proyecto Maven.
2. Ejecutar `mvn clean package` o ejecutar desde NetBeans.
3. Ejecutar la clase `com.gestorlab.Main` (run as Java Application) para iniciar la UI.
4. Ejecutar tests con `mvn test`.

## Estructura importante
- `src/main/java/com/gestorlab/...` código fuente
- `src/test/java/com/gestorlab/...` pruebas unitarias
- `src/main/resources/seed.sql` script de datos semilla

