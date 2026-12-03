package es.daw.calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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
}