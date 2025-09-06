import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese radio círculo: ");
        double radio = sc.nextDouble();
        Figura circulo = new Circulo(radio);
        System.out.print("Ingrese  lado 1 triángulo: ");
        double lado1 = sc.nextDouble();
        System.out.print("ingrese lado 2 triángulo: ");
        double lado2 = sc.nextDouble();
        System.out.print("ingrese lado 3 triángulo: ");
        double lado3 = sc.nextDouble();
        Figura triangulo = new Triangulo(lado1, lado2, lado3);
        System.out.print("ingrese lado cuadrado: ");
        double ladoCuadrado = sc.nextDouble();
        Figura cuadrado = new Cuadrado(ladoCuadrado);

        System.out.println("datos");

        circulo.mostrarInfo();
        triangulo.mostrarInfo();
        cuadrado.mostrarInfo();

        sc.close();
    }
}
