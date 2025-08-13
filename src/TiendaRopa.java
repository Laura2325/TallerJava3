import java.util.Scanner;

public class TiendaRopa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el tipo de prenda (camisa, pantalon, chaqueta): ");
        String prenda = sc.nextLine().toLowerCase();

        System.out.print("Ingrese la cantidad que desea comprar: ");
        int cantidad = sc.nextInt();

        double precio = 0;

        if (prenda.equals("camisa")) {
            precio = 25000;
        } else if (prenda.equals("pantalon")) {
            precio = 40000;
        } else if (prenda.equals("chaqueta")) {
            precio = 60000;
        } else {
            System.out.println("Tipo de prenda no válido.");
            sc.close();
            return;
        }

        double total = precio * cantidad;
        if (cantidad > 5) {
            total -= total * 0.15;
        }

        System.out.println("El total a pagar es: $" + total);

        sc.close();
    }
}
