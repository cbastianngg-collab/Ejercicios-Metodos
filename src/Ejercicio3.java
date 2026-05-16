import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        double cal1, cal2, cal3;

        System.out.print("Ingrese la primer calificación: ");
        cal1 = sc.nextDouble();

        System.out.print("Ingrese la segunda calificación: ");
        cal2 = sc.nextDouble();

        System.out.print("Ingrese la tercer calificación: ");
        cal3 = sc.nextDouble();
        promedio(cal1, cal2, cal3);
    }

    public static double promedio(double cal1, double cal2, double cal3) {
        double res = (cal1 + cal2 + cal3) / 3;
        System.out.println("El promedio es: " + res);
        evaluar(res);
        return res;
    }
    public static void evaluar(double promedioFinal) {
        if (promedioFinal >= 7.0) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }
    }
}
