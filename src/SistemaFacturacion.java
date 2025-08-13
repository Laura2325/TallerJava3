import java.util.Scanner;

public class SistemaFacturacion{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pedir el total de la compra
        System.out.println("Ingrese el total de la compra:  ");
        double totalCompra = scanner.nextDouble();

        //Pedir la cantidad de productos
        System.out.println("Ingrese la cantidad de los productos que compro");
        int cantidadProductos = scanner.nextInt();

        //Preguntar si tiene alguna membresia
        System.out.println("¿Tienes alguna membresia?  (si/no):  ");
        String respuestadelaMembresia = scanner.next();

        // Se pone una variable para el descuento total
        double descuento = 0;

        // Se aplica el descuento
        if (respuestadelaMembresia.equalsIgnoreCase("si")) {
            descuento += totalCompra * 0.10;
        }
        if (cantidadProductos > 10) {
            double descuentoAdicional = (totalCompra - descuento) * 0.05;
            descuento += descuentoAdicional;
        }
        // Se calcula el total final
        double totalFinal = totalCompra - descuento;
        System.out.println("El total a pagar despues de los descuentos es: $" + totalFinal);

        scanner.close();

    }
}
