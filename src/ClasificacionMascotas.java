import java.util.Scanner;

public class ClasificacionMascotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Tipo de animal (perro, gato, ave, otro): ");
        String animal = sc.nextLine().toLowerCase();

        System.out.print("Edad de la mascota: ");
        int edad = sc.nextInt();

        String veterinario;
        String recomendacion = "No se requiere vacunación adicional.";

        if (animal.equals("perro")) {
            veterinario = "Dr. Quintero - Perros";
            if (edad > 5) recomendacion = "Recomendación: Vacunación adicional.";
        } else if (animal.equals("gato")) {
            veterinario = "Dra. Valentina - Gatos";
            if (edad > 5) recomendacion = "Recomendación: Vacunación adicional.";
        } else if (animal.equals("ave")) {
            veterinario = "Dr. Muñoz - Aves";
        } else {
            veterinario = "Dra. Mary - General";
        }

        System.out.println("\nVeterinario asignado: " + veterinario);
        System.out.println(recomendacion);

        sc.close();
    }
}


