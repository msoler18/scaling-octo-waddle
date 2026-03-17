# Aplicación Java - Cálculo de Nota Definitiva (ACA POO1)

Aplicación de escritorio en Java para registrar estudiantes, ingresar dos notas parciales, calcular el promedio y almacenar los datos con operaciones CRUD (guardar, actualizar, eliminar). Desarrollada según los requisitos del ACA de Programación Orientada a Objetos 1.

## Requisitos

- JDK 8 o superior (Java 11 recomendado)
- IDE gratuito: Eclipse, NetBeans o IntelliJ IDEA Community Edition

## Estructura del proyecto

```
src/
  acapoo1/
    modelo/         Persona, Estudiante, InterpretadorNotas, InterpretadorOficial
    persistencia/   RepositorioRegistros, RepositorioEnMemoria
    vista/          VentanaPrincipal (Swing)
    Main.java       Punto de entrada
```

## Cómo abrir y ejecutar

### IntelliJ IDEA
1. File → Open → seleccione la carpeta `oop` (o la que contenga `src`).
2. Marque `src` como Sources Root si no lo detecta.
3. Ejecute la clase `acapoo1.Main` (clic derecho → Run 'Main.main()').

### Eclipse
1. File → Open Projects from File System → Directory → seleccione la carpeta del proyecto.
2. Asegúrese de que `src` sea un source folder.
3. Clic derecho en `Main.java` → Run As → Java Application.

### NetBeans
1. File → Open Project → seleccione la carpeta del proyecto (debe contener `src`).
2. Clic derecho en el proyecto → Run.

### Línea de comandos
Desde la raíz del proyecto (donde está la carpeta `src`):

```bash
javac -d out src/acapoo1/**/*.java src/acapoo1/*.java
java -cp out acapoo1.Main
```

En sistemas con glob expandido:

```bash
javac -d out src/acapoo1/modelo/*.java src/acapoo1/persistencia/*.java src/acapoo1/vista/*.java src/acapoo1/Main.java
java -cp out acapoo1.Main
```

## Funcionalidad

- **Ingreso de datos**: nombre del estudiante, asignatura, nota 1 y nota 2.
- **Cálculo**: promedio = (nota1 + nota2) / 2.
- **Interpretación**: Pierde (&lt; 2), Habilita (2.1–2.9), Gana (≥ 3).
- **Reporte**: tabla con nombre, asignatura, nota 1, nota 2, promedio e interpretación.
- **CRUD**: Guardar, Actualizar (seleccionando una fila) y Eliminar.

Las notas se validan en el rango 0–5.

## Conceptos POO aplicados

- **Encapsulamiento**: atributos privados y getters/setters en `Persona` y `Estudiante`.
- **Herencia**: `Estudiante` extiende `Persona`.
- **Abstracción**: interfaces `InterpretadorNotas` y `RepositorioRegistros`.
- **Polimorfismo**: `InterpretadorOficial` y `RepositorioEnMemoria` implementan esas interfaces; la ventana depende de las interfaces.

## Autor

Miguel Angel Soler Nuñez
Código: 1024525385
DIS07/51110/26V01/B1/VP15G/VG002


Proyecto ACA - Programación Orientada a Objetos 1.
