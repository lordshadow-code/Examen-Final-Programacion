# Examen-Final-Programacion
<<<<<<< HEAD

## Estructura del proyecto

- `CafeteriaUFPSO.java`: punto de entrada de la aplicación.
- `cafeteria/interfaz`: ventanas y componentes de la interfaz gráfica.
- `cafeteria/modelo`: productos, ventas e ítems del carrito.
- `cafeteria/datos`: carga y almacenamiento de inventario y ventas.

## Compilar y ejecutar

Desde la carpeta del proyecto, ejecuta:

```powershell
javac -encoding UTF-8 CafeteriaUFPSO.java cafeteria\modelo\*.java cafeteria\datos\*.java cafeteria\interfaz\*.java
java CafeteriaUFPSO
```
=======
# ☕ Sistema de Caja e Inventario – Cafetería UFPSO

## 1. Descripción del proyecto

El proyecto **Cafetería UFPSO** consiste en el desarrollo de una aplicación de escritorio diseñada para administrar las operaciones básicas de una cafetería universitaria.

Su objetivo principal es facilitar el control de los productos disponibles, gestionar las ventas y mantener un registro de las transacciones realizadas, evitando errores en los cálculos y en el control de existencias.

El sistema fue desarrollado utilizando el lenguaje de programación **Java**, con una interfaz gráfica creada mediante la biblioteca **Java Swing**.

La aplicación permite gestionar el inventario, realizar ventas desde una caja virtual y consultar el historial de ventas.

## 2. Objetivo del proyecto

Desarrollar un sistema informático que permita mejorar la administración de la Cafetería UFPSO mediante la automatización de los procesos de inventario y facturación.

Con esta aplicación se busca:

- Controlar las existencias de los productos.
- Agilizar el proceso de atención y cobro.
- Calcular automáticamente los precios y subtotales.
- Evitar ventas de productos sin existencias suficientes.
- Registrar las ventas realizadas.
- Conservar la información incluso después de cerrar el programa.

## 3. Tecnologías utilizadas

Para el desarrollo del proyecto se utilizaron las siguientes tecnologías:

- **Java:** lenguaje de programación utilizado para desarrollar la lógica y el funcionamiento del sistema.
- **Java Swing:** biblioteca utilizada para construir la interfaz gráfica de usuario.
- **ArrayList:** estructura de datos utilizada para almacenar las listas de productos, ventas y elementos del carrito.
- **JTable:** componente utilizado para mostrar la información del inventario, el carrito y el historial de ventas.
- **JComboBox:** permite seleccionar los productos disponibles.
- **JSpinner:** permite seleccionar la cantidad de productos que se desean comprar.
- **JOptionPane:** permite mostrar mensajes, solicitar información y confirmar operaciones.
- **Serializable:** permite guardar y recuperar objetos mediante archivos.
- **ObjectInputStream y ObjectOutputStream:** utilizados para leer y escribir los datos almacenados.

## 4. Funcionamiento del sistema

La aplicación cuenta con tres módulos principales, organizados mediante pestañas dentro de una misma ventana.

### 4.1. Módulo de inventario

Este módulo permite visualizar los productos disponibles en la cafetería.

Muestra la siguiente información:

- Identificación del producto (ID).
- Nombre del producto.
- Precio.
- Cantidad de existencias disponibles.

También permite agregar nuevas unidades al inventario mediante el botón **Agregar stock**.

El sistema valida que la cantidad ingresada sea un número válido y positivo. Después de realizar la operación, actualiza automáticamente las existencias y guarda los cambios.

### 4.2. Módulo de caja

Este módulo permite realizar las ventas de los productos de la cafetería.

Su funcionamiento consiste en:

1. Seleccionar un producto de la lista desplegable.
2. Elegir la cantidad que se desea comprar.
3. Presionar el botón **Agregar al carrito**.
4. Visualizar los productos seleccionados y sus respectivos subtotales.
5. Consultar el valor total de la compra.
6. Eliminar productos del carrito si es necesario.
7. Presionar **Finalizar venta** para confirmar la operación.

El sistema calcula automáticamente el subtotal de cada producto y el total de la compra.

Antes de registrar una venta, verifica que existan suficientes unidades en el inventario. Cuando se confirma la operación, descuenta automáticamente las cantidades vendidas y registra la transacción.

### 4.3. Módulo de ventas

Este módulo permite consultar el historial de las ventas realizadas.

La información que presenta es:

- Fecha y hora de la venta.
- Detalle de los productos vendidos.
- Cantidad de productos registrados en cada transacción.
- Valor total de la venta.

El historial permite llevar un seguimiento de las operaciones realizadas en la cafetería.

## 5. Estructura y organización del código

El proyecto está desarrollado principalmente en el archivo `CafeteriaUFPSO.java`.

Dentro de este archivo se encuentran las clases, métodos y componentes necesarios para el funcionamiento de la aplicación.

Se utilizan tres clases principales:

**Producto:** representa cada producto del inventario y almacena su identificador, nombre, precio y cantidad disponible.

**Item:** representa un producto agregado al carrito de compras, junto con la cantidad seleccionada y el cálculo de su subtotal.

**Venta:** almacena la información de cada transacción, incluyendo la fecha, el detalle de los productos vendidos y el total pagado.

También se utilizan diferentes métodos para crear las interfaces, agregar productos al carrito, actualizar existencias, calcular valores, registrar ventas y guardar información.

## 6. Almacenamiento de información

El sistema utiliza un archivo llamado `cafeteria.dat` para conservar los datos de la aplicación.

Este archivo almacena dos listas principales:

- La lista de productos con sus respectivas existencias.
- El historial de ventas realizadas.

Para guardar la información se utiliza la serialización de objetos de Java.

Cuando se inicia el programa, el sistema intenta cargar los datos almacenados en el archivo. Si no existe, crea un inventario inicial con cuatro productos:

| Producto            | Precio | Existencias iniciales |
| ------------------- | -----: | --------------------: |
| Café helado         | $4.500 |                    30 |
| Sándwich de pollo   | $7.000 |                    20 |
| Desayuno de la casa | $8.000 |                    15 |
| Soda de maracuyá    | $5.000 |                    25 |

Cada vez que se agrega inventario o se confirma una venta, la información se guarda para conservar los cambios.

## 7. Validaciones y controles

Para mejorar la confiabilidad del sistema se implementaron diferentes validaciones:

- Impedir agregar cantidades negativas o iguales a cero al inventario.
- Evitar agregar al carrito más productos de los disponibles.
- Impedir finalizar una venta cuando el carrito está vacío.
- Verificar que exista suficiente inventario antes de confirmar una venta.
- Solicitar confirmación antes de registrar el pago.
- Evitar operaciones matemáticas que produzcan desbordamientos de enteros.
- Controlar posibles errores al guardar o cargar los datos.

Estas validaciones permiten reducir errores durante el funcionamiento de la aplicación.

## 8. Cómo ejecutar el proyecto

Para ejecutar la aplicación se necesita tener instalado Java Development Kit (JDK).

**Requisitos:**

- Java JDK 21 o compatible.
- Un sistema operativo compatible con Java.
- El archivo `CafeteriaUFPSO.java`.
- El archivo `cafeteria.dat` para conservar los datos existentes.

**Pasos para ejecutar:**

1. Descargar o clonar el repositorio.
2. Abrir la carpeta del proyecto.
3. Abrir una terminal dentro de esa carpeta.
4. Compilar el programa utilizando:

```bash
javac -encoding UTF-8 CafeteriaUFPSO.java
```

5. Ejecutar la aplicación utilizando:

```bash
java CafeteriaUFPSO
```

6. Se abrirá la ventana principal con las tres pestañas: Inventario, Caja y Ventas.

**Importante:** se recomienda ejecutar el programa desde la carpeta donde se encuentra `cafeteria.dat`, para que pueda encontrar y conservar correctamente la información.

## 9. Aplicación de los conocimientos de programación

Durante el desarrollo de este proyecto se aplicaron diferentes conceptos fundamentales de programación:

- Programación orientada a objetos.
- Creación y utilización de clases y objetos.
- Manejo de atributos y métodos.
- Uso de estructuras de datos dinámicas.
- Implementación de interfaces gráficas.
- Manejo de eventos y botones.
- Lectura y escritura de archivos.
- Serialización de objetos.
- Validación de datos.
- Manejo de excepciones.

Estos conocimientos permitieron construir una aplicación funcional que integra diferentes procesos de administración en un solo sistema.

## 10. Limitaciones y posibles mejoras

Aunque el sistema permite gestionar las operaciones principales de la cafetería, existen algunas funcionalidades que podrían incorporarse en futuras versiones:

- Permitir registrar nuevos productos.
- Modificar los nombres y precios de los productos.
- Eliminar productos del inventario.
- Generar reportes de ventas.
- Incorporar estadísticas de productos más vendidos.
- Implementar copias de seguridad automáticas.
- Agregar diferentes tipos de usuarios y permisos.

## 11. Conclusión

El proyecto Cafetería UFPSO demuestra cómo la programación puede utilizarse para solucionar necesidades reales relacionadas con la administración de un establecimiento comercial.

Mediante Java y Java Swing se desarrolló una aplicación de escritorio que permite gestionar inventarios, realizar ventas y consultar transacciones de manera organizada.

Además, el proyecto permitió aplicar conocimientos de programación orientada a objetos, estructuras de datos, interfaces gráficas, almacenamiento de información y manejo de excepciones.

De esta manera, se obtiene una herramienta que facilita las operaciones básicas de una cafetería y demuestra la aplicación práctica de los conocimientos adquiridos durante el desarrollo de la asignatura de Programación.
>>>>>>> d0f31b30b7228dc0863fd7ad3a7509725b741820
