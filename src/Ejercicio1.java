import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        double b, h;
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el tamaño de la base: ");
        b = sc.nextDouble();
        System.out.print("Ingrese el tamaño de la altura: ");
        h = sc.nextDouble();
        System.out.println("El área es: "+area(b,h));
        System.out.println("El perímetro es: "+perimetro(b,h));
    }
    public static double area (double b, double h){
        return b*h;
    }
    public static double perimetro (double b, double h){
        return (b+h)*2;
    }
}
