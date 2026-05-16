import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el precio original del producto: ");
        double precioOriginal = sc.nextDouble();
        System.out.print("Ingrese el porcentaje de descuento: ");
        double porcentajeDescuento = sc.nextDouble();
        calcularDescuento(precioOriginal, porcentajeDescuento);
        sc.close();
    }
    public static double calcularDescuento(double precio, double porcentaje) {
        double montoDescontado = precio * (porcentaje / 100.0);

        calcularPrecioFinal(precio, montoDescontado);

        return montoDescontado;
    }
    public static void calcularPrecioFinal(double precio, double montoDescontado) {
        double precioFinal = precio - montoDescontado;
        System.out.printf("\n--- Resumen de la Compra ---");
        System.out.printf("\nDescuento aplicado: $%.2f", montoDescontado);
        System.out.printf("\nPrecio final a pagar: $%.2f\n", precioFinal);
    }
    }


