#  Analizador y Visualizador de Frecuencia de Palabras

Aplicación de escritorio en **Java (Swing)** que lee un archivo de texto, cuenta cuántas veces aparece cada palabra y permite visualizar los resultados de tres formas distintas: como lista ordenada, como árbol binario, o como un mapa hexagonal.

##  ¿De qué trata?

1. Al abrir la aplicación (**`Interfaz`**), el usuario selecciona un archivo `.txt` desde un explorador de archivos (por ejemplo, el `palabras.txt` incluido).
2. La clase **`App`** lee el archivo, separa el texto en palabras individuales y usa **`Lista`**/**`Celda`** para contar cuántas veces se repite cada una.
3. Con los resultados, **`VentanaOpciones`** deja elegir cómo visualizar la información:
   - **Lista** (`VentanaLista`): muestra las palabras ordenadas por frecuencia en un cuadro de diálogo.
   - **Árbol** (`Arbol`, `ArbolGrafico`): dibuja un árbol binario con las palabras/frecuencias.
   - **Mapa** (`Cuadro`, `Principal`): dibuja un mapa/cuadro de frecuencia usando celdas hexagonales (`hexagon.png`) donde el tamaño o color representa qué tan frecuente es cada palabra.

##  Requisitos

- **JDK 8 o superior** (`javac` y `java`).
- Entorno gráfico (la aplicación es una GUI de escritorio con Swing).
- BlueJ (opcional) — el proyecto incluye `package.bluej` para abrirse directamente ahí, y también un `equipo05.iml` por si se prefiere IntelliJ IDEA.

##  Cómo compilar y ejecutar

### Opción A: desde la terminal

```bash
# 1. Compilar todas las clases
javac *.java

# 2. Ejecutar
java Main
```

> Nota: este repositorio ya incluye los archivos `.class` precompilados, así que si no vas a modificar el código puedes ejecutar directamente `java Main` sin recompilar.

### Opción B: con BlueJ

1. Abre BlueJ y selecciona "Open Project" en esta carpeta.
2. Compila todo el proyecto.
3. Haz clic derecho en la clase `Main` → `void main(String[] args)`.

### Opción C: con IntelliJ IDEA

Abre la carpeta del proyecto (contiene `equipo05.iml`) directamente desde IntelliJ y ejecuta la clase `Main`.

##  Uso del programa

1. Se abre una ventana de bienvenida con el botón **"Seleccionar Archivo"**.
2. Elige un archivo de texto (puedes usar el `palabras.txt` de ejemplo incluido en este repositorio).
3. Aparecerá un menú con tres opciones: **Lista**, **Árbol** o **Mapa**, para elegir cómo ver la frecuencia de las palabras del texto.

##  Estructura del proyecto

```
equipo05-master/
├── Main.java              # Punto de entrada, abre la interfaz
├── Interfaz.java          # Ventana inicial para elegir el archivo
├── App.java                # Lógica para leer el archivo y contar palabras
├── Lista.java / Celda.java  # Estructura de datos para almacenar palabras y su frecuencia
├── VentanaOpciones.java       # Menú para elegir el tipo de visualización
├── VentanaLista.java            # Vista en forma de lista
├── Arbol.java / ArbolGrafico.java # Vista en forma de árbol binario
├── Cuadro.java / Principal.java     # Vista en forma de mapa hexagonal
├── Imagenes.java                      # Manejo de íconos/imágenes de la interfaz
├── palabras.txt                        # Archivo de texto de ejemplo
├── hexagon.png                          # Imagen usada en el mapa hexagonal
├── package.bluej                         # Proyecto de BlueJ
├── equipo05.iml                           # Proyecto de IntelliJ IDEA
└── doc/                                    # Documentación JavaDoc generada
```

## 📚 Documentación adicional

La carpeta `doc/` contiene documentación **JavaDoc** generada; ábrela desde `doc/index.html` en tu navegador para ver el detalle de cada clase.

##  Autores

Ariel Solis, Krisly Arias, Ximena Méndez
