# CRUD de contactos con interfaz gráfica y archivos de texto

Aplicación de escritorio en **Java Swing** que administra una agenda de contactos guardada en un archivo de texto. El formulario tiene los botones **Create**, **Read**, **Update** y **Delete**.

| Dato | Valor |
|---|---|
| Universidad | Universidad Nacional de Colombia |
| Asignatura | Programación Orientada a Objetos 2026-2S |
| Docente | Walter Hugo Arboleda Mazo |
| Actividad | Actividad 6: Interfaz Gráfica y Archivos de Texto |
| Estudiante | _(nombre del estudiante)_ |
| Material guía | [File Handling in Java with CRUD operations (GeeksforGeeks)](https://www.geeksforgeeks.org/java/file-handling-in-java-with-crud-operations/) |

## Funcionalidades

| Botón | Qué hace |
|---|---|
| **Create** | Agrega un contacto con el nombre y el número escritos en el formulario. No permite nombres ni números repetidos. |
| **Read** | Si hay un nombre escrito, busca ese contacto y muestra su número. Si el nombre está vacío, vuelve a leer el archivo y lista todos los contactos. |
| **Update** | Cambia el número del contacto que tiene el nombre escrito. |
| **Delete** | Elimina el contacto que tiene el nombre escrito, después de pedir confirmación. |
| **Limpiar** | Vacía los campos del formulario. |

Además:

- La tabla muestra todos los contactos del archivo y se actualiza después de cada operación.
- Al hacer clic en una fila de la tabla, sus datos pasan al formulario, lo que facilita usar Update y Delete.
- Los mensajes de éxito aparecen en la parte inferior de la ventana. Los errores también se muestran en un cuadro de diálogo.

### Validaciones

- El nombre es obligatorio, admite hasta 50 caracteres y no puede contener `!`, porque ese carácter separa el nombre del número en el archivo.
- El número solo admite dígitos, entre 7 y 15.
- Los nombres se comparan sin distinguir mayúsculas y minúsculas: `Ana` y `ana` son el mismo contacto.

## Capturas de la aplicación

| Create | Read | Update |
|---|---|---|
| ![Create](docs/img/01-create.png) | ![Read](docs/img/02-read.png) | ![Update](docs/img/03-update.png) |

## Archivo de datos

Los contactos se guardan en `contactos.txt`, dentro de la carpeta desde la que se ejecuta el programa. Si el archivo no existe, la aplicación lo crea vacío. Cada línea contiene un contacto con el formato del material guía, `nombre!numero`:

```text
Ana Gómez!3001112233
Carlos Peña!3104445566
Laura Ríos!3207778899
```

El archivo usa codificación UTF-8, así que conserva tildes y la letra ñ.

## Requisitos

- JDK 11 o superior.
- No necesita librerías externas.

## Cómo ejecutar

### Desde la terminal

En la carpeta raíz del proyecto (funciona igual en Windows, Linux y macOS):

```bash
javac -encoding UTF-8 -d out src/agenda/*.java src/agenda/modelo/*.java src/agenda/datos/*.java src/agenda/vista/*.java
java -cp out agenda.Main
```

### Desde un IDE

- **IntelliJ IDEA:** abrir la carpeta del proyecto, marcar `src` como *Sources Root* (clic derecho, *Mark Directory as*) y ejecutar `agenda.Main`.
- **NetBeans:** *File > New Project > Java with Ant > Java Project with Existing Sources*, agregar la carpeta `src` y ejecutar `agenda.Main`.
- **VS Code:** con el *Extension Pack for Java* instalado, abrir la carpeta y ejecutar `Main.java`.

## Estructura del proyecto

```text
crud-contactos-java/
├── README.md
├── docs/img/                         Capturas y diagramas
└── src/agenda/
    ├── Main.java                     Crea la ventana y arranca la aplicación
    ├── modelo/
    │   └── Contacto.java             Datos y validaciones de un contacto
    ├── datos/
    │   ├── ArchivoContactos.java     Operaciones CRUD sobre contactos.txt
    │   └── AgendaException.java      Errores que se muestran al usuario
    └── vista/
        └── FormularioContactos.java  Formulario Swing con los botones CRUD
```

La aplicación separa responsabilidades en tres capas:

- **Modelo (`Contacto`):** representa un contacto, valida sus datos y lo convierte en una línea del archivo y viceversa.
- **Datos (`ArchivoContactos`):** lee y escribe `contactos.txt`. La interfaz gráfica no accede al archivo directamente.
- **Vista (`FormularioContactos`):** muestra el formulario y la tabla, y llama a `ArchivoContactos` cuando se presiona un botón.

## Diagrama de clases

![Diagrama de clases](docs/img/diagrama-clases.png)

## Diagrama de casos de uso

![Diagrama de casos de uso](docs/img/diagrama-casos-uso.png)

## Relación con el material guía

El proyecto sigue el enfoque del artículo de GeeksforGeeks:

- Usa `RandomAccessFile` para leer el archivo línea por línea y agregar contactos al final.
- Guarda cada contacto como `nombre!numero`.
- Para actualizar y eliminar, escribe los contactos en un archivo temporal y luego reemplaza el original.

Respecto al código de la guía, se hicieron estos cambios:

| Material guía | Este proyecto |
|---|---|
| Recibe los datos como argumentos de la línea de comandos. | Recibe los datos desde un formulario gráfico. |
| Usa cuatro programas separados (`AddFriend`, `DisplayFriends`, `UpdateFriend`, `DeleteFriend`). | Reúne las cuatro operaciones en la clase `ArchivoContactos`. |
| Compara cadenas con `==`, que compara referencias y no el texto. | Compara con `equals` / `equalsIgnoreCase`. |
| Cierra los archivos manualmente con `close()`. | Usa *try-with-resources*, que cierra el archivo incluso si ocurre un error. |
| `writeBytes()` pierde las tildes y la ñ. | Escribe y lee el texto en UTF-8. |
| Copia el temporal sobre el original línea por línea. | Reemplaza el original con `Files.move` en un solo paso, para no dejarlo incompleto si algo falla. |
| Guarda el número como `long`. | Guarda el número como texto validado, para no perder ceros iniciales. |
