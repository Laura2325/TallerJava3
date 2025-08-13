import java.util.Scanner;

public class Parqueadero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese por favor el tiepo de vehículo (Carro, moto, bici): ");
        String vehiculo = sc.nextLine().toLowerCase();

        System.out.println("Ingrese por favor su hora de llegada: ");
        int hora = sc.nextInt();

        double costo = 0;

        if (vehiculo.equals("carro")) {
            costo = 7000;
        } else if (vehiculo.equals("moto")) {
            costo = 5000;
        } else if (vehiculo.equals("bici")) {
            costo = 3000;
        } else {
            System.out.println("Tipo de vehículo no válido.");
            sc.close();
            return;
        }

        if (hora >=20) {
            costo += costo * 0.20;
        }

        System.out.println("El costo total del parqueo es: $" + costo);

        sc.close();
    }
}