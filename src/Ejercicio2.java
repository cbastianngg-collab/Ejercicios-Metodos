import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        double fahrenheit, celsius;
        do {
            System.out.println("MENÚ DE OPCIONES");
            System.out.println("1. Celsisus a Fahrenheit");
            System.out.println("2. Fahrenheit a Celsius: ");
            System.out.println("3. Salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();
            switch (opcion){
                case 1:
                    System.out.print("Ingrese °C: ");
                    celsius = sc.nextDouble();
                    System.out.println("En °F: "+deCaFr(celsius));
                break;
                case 2:
                    System.out.print("Ingrese °F: ");
                    fahrenheit = sc.nextDouble();
                    System.out.println("En °C: "+deFraC(fahrenheit));
                    break;
            }
        }while(opcion != 3);
    }
    public static double deCaFr(double celsius){
        return (celsius*(9.0/5.0))+32;
    }
    public static double deFraC(double fahrenheit){
        return (fahrenheit-32)/1.8;
    }
}
