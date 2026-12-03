package es.daw.calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

public class TestCalculadora {
    
@Test 
public void testSuma() {
    double resultado = Calculadora.sumar(2, 3);
    assertEquals(5,resultado, "La suma de 2+3 debe ser 5");
}

@Test 
public void testResta() {
    double resultado = Calculadora.restar(5, 3);
    assertEquals(2, resultado, "La resta de 5-3 debe ser 2");
}

@Test
public void testMultiplicacion() {
    double resultado = Calculadora.multiplicar(4, 3);
    assertEquals(12, resultado, "La multiplicación de 4*3 debe ser 12");
}

@Test 
public void testDivision() {
    double resultado = Calculadora.dividir(10, 2);
    assertEquals(5, resultado, "La división de 10/2 debe ser 5");
}

@Test
public void testPotencia() {
    double resultado = Calculadora.potencia(2, 3);
    assertEquals(8, resultado, "La potencia de 2^3 debe ser 8");
}

@Test 
public void testRaizCuadrada() {
    double resultado = Calculadora.raizCuadrada(16);
    assertEquals(4, resultado, "La raíz cuadrada de 16 debe ser 4");
}

@Test 
public void testSeno() {
    double resultado = Calculadora.seno(30);
    assertEquals(0.5, resultado, 0.0001, "El seno de 30 grados debe ser 0.5");
}

@Test
public void testCoseno() {
    double resultado = Calculadora.coseno(60);
    assertEquals(0.5, resultado, 0.0001, "El coseno de 60 grados debe ser 0.5");
}
@Test 
public void testCelsiusAFahrenheit() {
    double resultado = Calculadora.celsiusAFahrenheit(0);
    assertEquals(32, resultado, "0 grados Celsius deben ser 32 grados Fahrenheit");
}

@Test
public void testFahrenheitACelsius() {
    double resultado = Calculadora.fahrenheitACelsius(32);
    assertEquals(0, resultado, "32 grados Fahrenheit deben ser 0 grados Celsius");
}
@Test
public void testDivisionPorCero() {
    double resultado = Calculadora.dividir(10, 0);
    assertEquals(Double.NaN, resultado, "La división de 10/0 debe ser NaN");
}
@Test
public void testKilometrosAMillas() {
    double resultado = Calculadora.kilometrosAMillas(1);
    assertEquals(0.621371, resultado, 0.000001, "1 kilómetro debe ser aproximadamente 0.621371 millas");
}
@Test 
public void testMillasAKilometros() {
    double resultado = Calculadora.millasAKilometros(1);
    assertEquals(1.60934, resultado, 0.00001, "1 milla debe ser aproximadamente 1.60934 kilómetros");  
}
@Test 
public void testSenoCero() {
    double resultado = Calculadora.seno(0);
    assertEquals(0, resultado, 0.0001, "El seno de 0 grados debe ser 0");
}
@Test
public void testCosenoCero() {
    double resultado = Calculadora.coseno(0);
    assertEquals(1, resultado, 0.0001, "El coseno de 0 grados debe ser 1");
}
@Test 
public void testRaizCuadradaNegativa() {
    double resultado = Calculadora.raizCuadrada(-4);
    assertEquals(Double.NaN, resultado, "La raíz cuadrada de un número negativo debe ser NaN");
}
@Test 
public void testCelsiusAFahrenheitNegativo() {
    double resultado = Calculadora.celsiusAFahrenheit(-40);
    assertEquals(-40, resultado, "La conversión de -40 grados Celsius debe ser -40 grados Fahrenheit");
}
@Test 
public void testFahrenheitACelsiusNegativo() {
    double resultado = Calculadora.fahrenheitACelsius(-40);
    assertEquals(-40, resultado, "La conversión de -40 grados Fahrenheit debe ser -40 grados Celsius");
}
@Test
public void testKilogramosALibras() {
    double resultado = Calculadora.kilogramosALibras(1);
    assertEquals(2.20462, resultado, 0.00001, "1 kilogramo debe ser aproximadamente 2.20462 libras");
}
@Test 
public void testLibrasAKilogramos() {
    double resultado = Calculadora.librasAKilogramos(1);
    assertEquals(0.453592, resultado, 0.000001, "1 libra debe ser aproximadamente 0.453592 kilogramos");
}
@Test
public void testPotenciaCero() {
    double resultado = Calculadora.potencia(5, 0);
    assertEquals(1, resultado, "Cualquier número elevado a la potencia de 0 debe ser 1");
}
@Test
public void testPotenciaUno() {
    double resultado = Calculadora.potencia(5, 1);
    assertEquals(5, resultado, "Cualquier número elevado a la potencia de 1 debe ser el mismo número");
}
@Test
public void testPotenciaNegativa() {
    double resultado = Calculadora.potencia(2, -2);
    assertEquals(0.25, resultado, 0.0001, "2 elevado a la potencia de -2 debe ser 0.25");
}
@Test 
public void testConstructor() {
    Calculadora calc = new Calculadora();
    assertNotNull(calc, "El constructor de la clase Calculadora debe crear una instancia no nula");
}

@Test
public void testLeerNumeroValido() {
    Scanner scanner = new Scanner(new ByteArrayInputStream("25\n".getBytes(StandardCharsets.UTF_8)));
    double resultado = Calculadora.leerNumero(scanner, "Introduce número: ");
    assertEquals(25, resultado, "Debe leer correctamente el número 25");
}

@Test
public void testLeerNumeroInvalidoYLuegoValido() {
    PrintStream salidaOriginal = System.out;
    ByteArrayOutputStream salidaConsola = new ByteArrayOutputStream();
    System.setOut(new PrintStream(salidaConsola));

    try {
        Scanner scanner = new Scanner(new ByteArrayInputStream("abc\n42\n".getBytes(StandardCharsets.UTF_8)));
        double resultado = Calculadora.leerNumero(scanner, "Introduce número: ");
        assertEquals(42, resultado, "Tras un error de formato, debe leer el número válido 42");
        assertTrue(salidaConsola.toString().contains("Error: Debes introducir un número válido."),
                "Debe mostrar el mensaje de error cuando no se introduce un número");
    } finally {
        System.setOut(salidaOriginal);
    }
}

@Test
public void testMainSalir() {
    InputStream entradaOriginal = System.in;
    PrintStream salidaOriginal = System.out;
    ByteArrayOutputStream salidaConsola = new ByteArrayOutputStream();

    try {
        System.setIn(new ByteArrayInputStream("0\n".getBytes(StandardCharsets.UTF_8)));
        System.setOut(new PrintStream(salidaConsola));

        Calculadora.main(new String[]{});

        assertTrue(salidaConsola.toString().contains("Saliendo de la calculadora..."),
                "El método main debe iniciar el menú y salir al pulsar 0");
    } finally {
        System.setIn(entradaOriginal);
        System.setOut(salidaOriginal);
    }
}

@Test
public void testMenuTodasLasOpciones() {
    InputStream entradaOriginal = System.in;
    PrintStream salidaOriginal = System.out;
    ByteArrayOutputStream salidaConsola = new ByteArrayOutputStream();

    String entradaSimulada = String.join("\n",
            "texto",          // Fuerza InputMismatchException en el menú
            "99",             // Fuerza opción no válida (default)
            "1", "2", "3",    // 1. Sumar
            "2", "5", "3",    // 2. Restar
            "3", "4", "3",    // 3. Multiplicar
            "4", "10", "2",   // 4. Dividir
            "5", "2", "3",    // 5. Potencia
            "6", "16",        // 6. Raíz cuadrada
            "7", "30",        // 7. Seno
            "8", "60",        // 8. Coseno
            "9", "0",         // 9. Celsius a Fahrenheit
            "10", "32",       // 10. Fahrenheit a Celsius
            "11", "1",        // 11. Kilómetros a millas
            "12", "1",        // 12. Millas a kilómetros
            "13", "1",        // 13. Kilogramos a libras
            "14", "1",        // 14. Libras a kilogramos
            "0"               // 0. Salir
    ) + "\n";

    try {
        System.setIn(new ByteArrayInputStream(entradaSimulada.getBytes(StandardCharsets.UTF_8)));
        System.setOut(new PrintStream(salidaConsola));

        Calculadora.menu();

        String salida = salidaConsola.toString();
        assertTrue(salida.contains("Error: Debes introducir un número entero"),
                "Debe avisar si la opción del menú no es un entero");
        assertTrue(salida.contains("Opción no válida"),
                "Debe avisar si el número de opción no existe");
        assertTrue(salida.contains("El resultado de la suma es: 5.0"),
                "Debe mostrar el resultado de la suma en el menú");
        assertTrue(salida.contains("Saliendo de la calculadora..."),
                "Debe finalizar correctamente al elegir la opción 0");
    } finally {
        System.setIn(entradaOriginal);
        System.setOut(salidaOriginal);
    }
}



}