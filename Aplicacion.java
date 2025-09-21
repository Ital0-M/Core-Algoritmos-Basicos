import Clases.Algoritmos;

public class Aplicacion {
    public static void main(String args[]){
        System.out.println("Es par 4: " + Algoritmos.esPar(4));
        System.out.println("Es par 7: " + Algoritmos.esPar(7));
        System.out.println("Es primo 5: " + Algoritmos.esPrimo(5));
        System.out.println("Es primo 8: " + Algoritmos.esPrimo(8));
        System.out.println("String al reves de hola: " + Algoritmos.stringAlReves("hola"));
        System.out.println("Es palindromo radar: " + Algoritmos.esPalindromo("radar"));
        System.out.println("java es palindromo : " + Algoritmos.esPalindromo("java"));
        System.out.println("Secuencia FizzBuzz hasta 15:");
        Algoritmos.secuenciaFizzBuzz(15);
    }
}
