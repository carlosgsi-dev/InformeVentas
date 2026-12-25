# Informe de Ventas en Java (Swing)

Aplicación de escritorio desarrollada en **Java** con **Swing**. Permite visualizar un informe sencillo de productos en una tabla y calcular el importe total de las ventas.

## Características

- **Interfaz gráfica (`JFrame`):** Ventana principal centrada con título descriptivo.
- **Tabla de datos (`JTable` + `JScrollPane`):** Muestra el listado de productos y sus precios mediante un `DefaultTableModel` con datos simulados en código.
- **Cálculo de totales:** Botón interactivo que recorre la columna de precios, calcula la suma total y actualiza el resultado en pantalla (`JLabel`).

## Tecnologías utilizadas

- **Java** (JDK 8 o superior)
- **Java Swing** (`javax.swing`, `java.awt`)