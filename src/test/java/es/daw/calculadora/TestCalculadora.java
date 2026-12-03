package es.daw.calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;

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

}

