# U3-ejercicio37
# Jerarquía de Electrodomésticos y Eficiencia Energética

## Objetivo principal del ejercicio

Implementar un sistema en Java que represente distintos electrodomésticos mediante herencia, reutilizando atributos y métodos comunes y especializando el cálculo de sus gastos eléctricos anuales.

## Descripción

Se creó una clase base llamada `Electrodomestico`, que contiene los atributos marca, precio base y coeficiente de consumo.

A partir de esta clase se desarrollaron dos clases hijas:

- `Lavarropa`: incorpora capacidad en kilogramos, cantidad de programas de lavado y categoría energética.
- `Heladera`: incorpora capacidad del freezer, tecnología No Frost y categoría energética.

Cada clase hija sobrescribe el método `calcularGastoAnual()` para aplicar ajustes según su eficiencia energética y características particulares.

## Conceptos aplicados

- Herencia.
- Encapsulamiento.
- Constructores.
- Sobrescritura de métodos.
- Uso de `super`.
- Polimorfismo.

## Resultado

El programa crea diferentes electrodomésticos, muestra sus características y calcula los gastos eléctricos anuales estimados, incluyendo un resumen del costo operativo total.

Los valores de consumo, tarifas y ajustes energéticos son ficticios y se utilizan con fines educativos.

![U3 ejercicio37](U3%20ejercicio37.png)
