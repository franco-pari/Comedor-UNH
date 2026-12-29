# Sistema de Control de Comedor Universitario

Este es mi proyecto final del curso **Técnicas de Programación y Estructura de Datos** (2026-II), en Ingeniería de Sistemas de la Universidad Nacional de Huancavelica.

**Autor:** Franco Royer Pari Sedano  
**Docente:** Roly Alcides Cristobal Lara

## ¿De qué trata?
En un comedor universitario hay que saber quién está esperando, a quién ya se atendió y evitar que alguien reciba dos veces la misma ración. Este programa de consola, hecho en Java, se encarga de eso y guarda la información en NeoDatis.

## ¿Qué puedo hacer con él?
- Registrar estudiantes, buscarlos por código y listarlos.
- Ponerlos en la cola y atenderlos en desayuno, almuerzo o cena.
- Deshacer la última atención si me equivoqué.
- Ver cuántos fueron atendidos hoy.

## Estructuras de datos que usé
- **Cola (hecha por mí):** quien llega primero, se atiende primero.
- **Pila (hecha por mí):** para deshacer, sale primero lo último que entró.
- **LinkedHashMap:** me permite encontrar rápido a un estudiante por su código.
- **LinkedHashSet:** no admite repetidos, así que evita la doble ración.

## ¿Cómo está organizado?
    src/comedor/
      Main.java         el menú
      Comedor.java      las reglas del comedor
      ComedorDAO.java   la conexión con NeoDatis
      Estudiante.java   los datos del estudiante
      Cola.java
      Pila.java
    test/Pruebas.java   las pruebas
    lib/                la librería NeoDatis
    datos/comedor.odb   la base de datos

## ¿Por qué NeoDatis?
Es una base de datos orientada a objetos: guarda los objetos tal cual, sin crear tablas ni escribir SQL.

## ¿Cómo lo ejecuto?
Necesitas JDK 17 o superior. Desde la carpeta del proyecto, en macOS o Linux:

    javac -cp "lib/*" -d out src/comedor/*.java test/Pruebas.java
    java -cp "out:lib/*" comedor.Main

En Eclipse basta con agregar el `.jar` al Build Path y ejecutar `Main.java`.

## Pruebas
    java -cp "out:lib/*" Pruebas

Son 9 pruebas. Revisan el registro, los códigos repetidos, los estudiantes no registrados, la atención, la doble ración, el guardado en NeoDatis, el deshacer y el orden de la cola y la pila. Si todo va bien, al final aparece `Fallos: 0`.

## Control de versiones
Uso Git para guardar los cambios y GitHub para compartir el proyecto.

## Lo que me gustaría mejorar
Por ahora, la cola y el historial para deshacer se pierden al cerrar el programa. Más adelante me gustaría corregirlo y agregar una interfaz gráfica y reportes por fechas.
