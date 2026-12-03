package es.daw.calculadora;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {
        menu();
    }
    public static void menu() {
        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println();
            System.out.println("======================================");
            System.out.println("       CALCULADORA SUPER TOTAL");
            System.out.println("======================================");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Potencia");
            System.out.println("6. Raiz cuadrada");
            System.out.println("7. Seno (grados)");
            System.out.println("8. Coseno (grados)");
            System.out.println("9. Celsius a Fahrenheit");
            System.out.println("10. Fahrenheit a Celsius");
            System.out.println("11. Kilometros a millas");
            System.out.println("12. Millas a kilometros");
            System.out.println("13. Kilogramos a libras");
            System.out.println("14. Libras a kilogramos");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            try{
                opcion = teclado.nextInt();
                teclado.nextLine();

                switch(opcion){
                case 1 : 
                double numsuma1 = leerNumero(teclado, "Introduce el primer numero: ");
                double numsuma2 = leerNumero(teclado, "Introduce el segundo numero: ");
                double resultadosuma = sumar(numsuma1, numsuma2);
                System.out.println("El resultado de la suma es: " + resultadosuma);
                break;
                case 2 :
                double numresta1 = leerNumero(teclado, "Introduce el primer numero: ");
                double numresta2 = leerNumero(teclado, "Introduce el segundo numero: ");
                double resultadoresta = restar(numresta1, numresta2);
                System.out.println("El resultado de la resta es: " + resultadoresta);
                break;
                case 3 : 
                double nummult1 = leerNumero(teclado, "Introduce el primer numero: ");
                double nummult2 = leerNumero(teclado, "Introduce el segundo numero: ");
                double resultadomult = multiplicar(nummult1, nummult2);
                System.out.println("El resultado de la multiplicacion es: " + resultadomult);
                break;
                case 4 : 
                double numdiv1 = leerNumero(teclado, "Introduce el primer numero: ");
                double numdiv2 = leerNumero(teclado, "Introduce el segundo numero: ");
                double resultadodiv = dividir(numdiv1, numdiv2);
                System.out.println("El resultado de la division es: " + resultadodiv);
                break;
                case 5 : 
                double numpot1 = leerNumero(teclado, "Introduce la base: ");
                double numpot2 = leerNumero(teclado, "Introduce el exponente: ");
                double resultadopot = potencia(numpot1, numpot2);
                System.out.println("El resultado de la potencia es: " + resultadopot);
                break;
                case 6 : 
                double numraiz1 = leerNumero(teclado, "Introduce el numero: ");
                double resultadoraiz = raizCuadrada(numraiz1);
                System.out.println("El resultado de la raíz cuadrada es: " + resultadoraiz);
                break;
                case 7 : 
                double numseno1 = leerNumero(teclado, "Introduce el angulo en grados: ");
                double resultadorseno = seno(numseno1);
                System.out.println("El resultado del seno es: " + resultadorseno);
                break;
                case 8 : 
                double numcoseno1 = leerNumero(teclado, "Introduce el angulo en grados: ");
                double resultadocoseno = coseno(numcoseno1);
                System.out.println("El resultado del coseno es: " + resultadocoseno);
                break;
                case 9 : 
                double numcelsius1 = leerNumero(teclado, "Introduce la temperatura en Celsius: ");
                double resultadocelsius = celsiusAFahrenheit(numcelsius1);
                System.out.println("El resultado en Fahrenheit es: " + resultadocelsius);
                break;
                case 10 : 
                double numfahrenheit1 = leerNumero(teclado, "Introduce la temperatura en Fahrenheit: ");
                double resultadofahrenheit = fahrenheitACelsius(numfahrenheit1);
                System.out.println("El resultado en Celsius es: " + resultadofahrenheit);
                break;
                case 11 : 
                double numkilometros1 = leerNumero(teclado, "Introduce la distancia en kilometros: ");
                double resultadokilometros = kilometrosAMillas(numkilometros1);
                System.out.println("El resultado en millas es: " + resultadokilometros);
                break;
                case 12 : 
                double nummillas1 = leerNumero(teclado, "Introduce la distancia en millas: ");
                double resultadomillas = millasAKilometros(nummillas1);
                System.out.println("El resultado en kilometros es: " + resultadomillas);
                break;
                case 13 : 
                double numkilogramos1 = leerNumero(teclado, "Introduce el peso en kilogramos: ");
                double resultadokilogramos = kilogramosALibras(numkilogramos1);
                System.out.println("El resultado en libras es: " + resultadokilogramos);
                break;
                case 14 : 
                double numlibras1 = leerNumero(teclado, "Introduce el peso en libras: ");
                double resultadolibras = librasAKilogramos(numlibras1);
                System.out.println("El resultado en kilogramos es: " + resultadolibras);
                break;
                case 0 : System.out.println("Saliendo de la calculadora..."); break;
                default : System.out.println("Opcion no valida"); break;
            }
            }catch(InputMismatchException e){
                System.out.println("Error: Debes introducir un numero entero");
                teclado.nextLine();
                opcion = -1;
            }

        } while (opcion != 0);

        teclado.close();
    }

    public static double leerNumero(Scanner teclado, String mensaje) {
        double numero;
        while (true) {
            System.out.print(mensaje);
            try {
                numero = teclado.nextDouble();
                teclado.nextLine();
                return numero;
            } catch (InputMismatchException e) {
                System.out.println("Error: Debes introducir un número válido.");
                teclado.nextLine();
            }
        }
       
    }
    public static double sumar(double a, double b) {
        return a + b;
    }
    public static double restar(double a, double b) {
        return a - b;
    }
    public static double multiplicar(double a, double b) {
        return a * b;
    }
    public static double dividir(double a, double b) {

        if(b == 0) {
            System.out.println("Error: No se puede dividir entre cero.");
            return Double.NaN; // Devuelve NaN para indicar un error
        }else{
            return a / b;
        }
    }
    public static double potencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }
    public static double raizCuadrada(double numero) {
        if (numero < 0) {
            System.out.println("Error: No se puede calcular la raíz cuadrada de un número negativo.");
            return Double.NaN; // Devuelve NaN para indicar un error
        } else {
            return Math.sqrt(numero);
        }
    }
    public static double seno(double grados) {
        double radianes = Math.toRadians(grados);
        return Math.sin(radianes);
    }
    public static double coseno(double grados) {
        double radianes = Math.toRadians(grados);
        return Math.cos(radianes);
    }
    public static double celsiusAFahrenheit(double celsius) {
        return (celsius * 9/5) + 32;
    }
    public static double fahrenheitACelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5/9;
    }
    public static double kilometrosAMillas(double kilometros) {
        return kilometros * 0.621371;
    }
    public static double millasAKilometros(double millas) {
        return millas / 0.621371;
    }
    public static double kilogramosALibras(double kilogramos) {
        return kilogramos * 2.20462;
    }
    public static double librasAKilogramos(double libras) {
        return libras / 2.20462;
    }

}
