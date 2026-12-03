package eva3_22_areas;

import java.util.Scanner;

public class Eva3_22_AREAS {

    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int opcion;

        System.out.println("--- CÁLCULO DE ÁREAS ---");
        System.out.println("1. Círculo");
        System.out.println("2. Rectángulo");
        System.out.println("3. Triángulo");
        System.out.print("Elige una opción (1-3): ");
        opcion = captu.nextInt();

        switch (opcion) {
            case 1:
                System.out.print("Introduce el radio del círculo: ");
                double radio = captu.nextDouble();
                System.out.println("El área del círculo es: " + calcularAreaCirculo(radio));
                break;

            case 2:
                System.out.print("Introduce la base del rectángulo: ");
                double baseRect = captu.nextDouble();
                System.out.print("Introduce la altura del rectángulo: ");
                double alturaRect = captu.nextDouble();
                System.out.println("El área del rectángulo es: " + calcularAreaRectangulo(baseRect, alturaRect));
                break;

            case 3:
                System.out.print("Introduce la base del triángulo: ");
                double baseTri = captu.nextDouble();
                System.out.print("Introduce la altura del triángulo: ");
                double alturaTri = captu.nextDouble();
                System.out.println("El área del triángulo es: " + calcularAreaTriangulo(baseTri, alturaTri));
                break;

            default:
                System.out.println("Opción no válida. Debes elegir entre 1 y 3.");
                break;
        }
        
        captu.close();
    }

    // Método para calcular el área del círculo: π * r (cuadrado)
    public static double calcularAreaCirculo(double radio) {
        return Math.PI * Math.pow(radio, 2);
    }

    // Método para calcular el área del rectángulo: base * altura
    public static double calcularAreaRectangulo(double base, double altura) {
        return base * altura;
    }

    // Método para calcular el área del triángulo: (base * altura) / 2
    public static double calcularAreaTriangulo(double base, double altura) {
        return (base * altura) / 2.0;
    }
}