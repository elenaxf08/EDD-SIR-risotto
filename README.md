# Calculadora Super Total
 
Calculadora de terminal escrita en Java. Realiza operaciones básicas, funciones trigonométricas y conversiones de unidades desde un menú interactivo.
 
## Requisitos
 
| Herramienta | Versión |
|---|---|
| Java (JDK) | 17 o superior |
| Maven | 3.9 o superior |
 
## Instalación
 
```bash
git clone https://github.com/elenaxf08/EDD-SIR-risotto.git
cd EDD-SIR-risotto
```
 
## Compilar y ejecutar
 
**Opción 1: generar el `.jar` y ejecutarlo**
 
```bash
mvn package
java -jar target/calculadora-terminal-1.0-SNAPSHOT.jar
```
 
**Opción 2: compilar y ejecutar sin Maven**
 
```bash
javac -d out src/main/java/es/daw/calculadora/Calculadora.java
java -cp out es.daw.calculadora.Calculadora
```
 
**Opción 3: desde Visual Studio Code**
 
Abrir `src/main/java/es/daw/calculadora/Calculadora.java` y pulsar **Run** encima del método `main`, o `F5` para ejecutar en modo depuración.
 
## Uso
 
Al arrancar se muestra el menú:
 
```text
======================================
       CALCULADORA SUPER TOTAL
======================================
1. Sumar
2. Restar
3. Multiplicar
4. Dividir
5. Potencia
6. Raiz cuadrada
7. Seno (grados)
8. Coseno (grados)
9. Celsius a Fahrenheit
10. Fahrenheit a Celsius
11. Kilometros a millas
12. Millas a kilometros
13. Kilogramos a libras
14. Libras a kilogramos
0. Salir
Elige una opcion:
```
 
1. Escribir el número de la opción y pulsar **Intro**.
2. Introducir los datos que pide la calculadora.
3. Se muestra el resultado y se vuelve al menú.
4. Para salir, elegir la opción **0**.
 
### Operaciones disponibles
 
| Opción | Operación |
|---|---|
| 1 | Sumar |
| 2 | Restar |
| 3 | Multiplicar |
| 4 | Dividir |
| 5 | Potencia |
| 6 | Raíz cuadrada |
| 7 | Seno |
| 8 | Coseno |
| 9 | Celsius → Fahrenheit |
| 10 | Fahrenheit → Celsius |
| 11 | Kilómetros → millas |
| 12 | Millas → kilómetros |
| 13 | Kilogramos → libras |
| 14 | Libras → kilogramos |
 
### Ejemplo de uso
 
```text
Elige una opcion: 10
Introduce la temperatura en Fahrenheit: 212
El resultado en Celsius es: 100.0
```
 
### Notas
 
- Los ángulos del seno y el coseno se introducen en **grados**.
- En algunas operaciones con decimales el resultado puede mostrar pequeños errores de redondeo (por ejemplo, `0.49999999999999994` en lugar de `0.5`). Es el comportamiento normal de los números `double` en Java.
- Según el idioma del sistema, los decimales pueden tener que escribirse con **coma** (`2,5`) en lugar de punto (`2.5`).
 
## Control de errores
 
| Situación | Mensaje | Qué ocurre |
|---|---|---|
| Se escribe una letra en el menú | `Error: Debes introducir un numero entero` | Vuelve a mostrar el menú. |
| Opción que no existe (por ejemplo, `99`) | `Opcion no valida` | Vuelve a mostrar el menú. |
| Se escribe una letra al pedir un número | `Error: Debes introducir un número válido.` | Vuelve a pedir el número. |
| División entre 0 | `Error: No se puede dividir entre cero.` | El resultado es `NaN`. |
| Raíz cuadrada de un número negativo | `Error: No se puede calcular la raíz cuadrada de un número negativo.` | El resultado es `NaN`. |
 
`NaN` (*Not a Number*) indica que la operación no tiene un resultado válido.