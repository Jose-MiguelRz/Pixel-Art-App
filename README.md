# Pixel Art Editor (Java)

Aplicación de **edición de pixel art desarrollada en Java usando Swing**.  
Permite crear dibujos en una cuadrícula de píxeles, seleccionar colores, borrar, y exportar el resultado como imagen.

El programa funciona mediante una interfaz gráfica simple basada en eventos de mouse y controles de interfaz.

---

## Estructura del proyecto

El programa está dividido en cuatro clases principales:
Starter.java
MainMenu.java
AppWindow.java
Canvas.java


Cada una tiene una responsabilidad específica dentro del flujo de la aplicación.

---

## Flujo del programa

El flujo general del programa es el siguiente:

1. El programa inicia en `Starter.java`.
2. Se abre el **menú principal**.
3. El usuario puede:
   - Crear un nuevo lienzo
   - Cargar una imagen existente
   - Salir del programa
4. Si se crea un nuevo lienzo, se abre la **ventana principal de dibujo**.
5. El usuario puede dibujar, cambiar colores, borrar o guardar la imagen.

---

## Starter.java

Es el **punto de entrada del programa**.

Simplemente inicializa el menú principal.

public class Starter {

    public static void main(String[] args) {	
        MainMenu starter = new MainMenu();
    }

}

MainMenu.java
Representa el menú principal de la aplicación.

Contiene tres botones principales:

Botón	Función
Create New	Abre una nueva ventana de dibujo
Load	Permite cargar una imagen existente
Exit	Cierra el programa
Cuando el usuario selecciona Create New, se crea una instancia de AppWindow, que es la interfaz de dibujo.

El botón Load usa JFileChooser para seleccionar una imagen del sistema y cargarla dentro del canvas.

AppWindow.java
Es la ventana principal donde se realiza el dibujo.

Esta clase controla:

La interfaz gráfica

La selección de colores

Los eventos del mouse

El guardado de imágenes

Las herramientas de dibujo

Contiene los siguientes componentes principales:

Canvas
Área donde se dibuja el pixel art.

Paleta de colores
Incluye varios colores predefinidos como:

Black

Blue

Cyan

Gray

Green

Orange

Pink

Red

Yellow

Purple

Brown

Lavander

Light Green

Selector RGB
Tres sliders permiten crear colores personalizados modificando:

Red

Green

Blue

El color resultante se muestra en el botón Custom.

Herramientas
Herramienta	Función
Eraser	Borra píxeles
Dark Mode	Cambia el fondo del canvas a negro
Light Mode	Cambia el fondo a blanco
Clear Canvas	Limpia completamente el lienzo
Sistema de dibujo
El lienzo funciona mediante una cuadrícula de píxeles.

Cada celda tiene un tamaño fijo de:
20 x 20 píxeles

Cuando el usuario hace clic en el canvas:

Se calcula la posición del mouse.

Se determina la celda correspondiente.

Se dibuja un rectángulo en esa celda con el color seleccionado.

También es posible dibujar arrastrando el mouse.

Canvas.java
La clase Canvas es responsable de manejar el buffer de dibujo.

Utiliza un objeto:
BufferedImage
Este objeto almacena el contenido del lienzo.

Funciones principales del canvas:

Dibujar píxeles

Borrar píxeles

Renderizar la cuadrícula

Manejar eventos de arrastre del mouse

Generar la imagen final para exportación

Cada vez que se dibuja, el contenido del BufferedImage se actualiza y se vuelve a renderizar.

Guardado de imágenes
El programa permite guardar el dibujo en dos formatos:

PNG
Mantiene transparencia

El fondo blanco se convierte en transparente

JPG
Imagen sin transparencia

Fondo completamente opaco

El usuario puede introducir el nombre del archivo y elegir el formato.

Antes de guardar, el programa limpia caracteres inválidos del nombre.

Carga de imágenes
Desde el menú principal se puede cargar una imagen existente.

El proceso es:

Se abre un JFileChooser

El usuario selecciona una imagen

La imagen se carga en el Canvas

El usuario puede seguir editándola

Tecnologías utilizadas
Java

Java Swing

AWT Graphics

BufferedImage

Event Listeners

Mouse Events

Compilación
Para compilar el proyecto:

javac *.java

Ejecución
Para ejecutar el programa:

java Starter
