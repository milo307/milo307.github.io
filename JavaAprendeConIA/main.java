
import java.util.Scanner;

public class Main {

    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n================================");
            System.out.println("       JAVA APRENDE CON IA");
            System.out.println("================================");
            System.out.println("1. Variables y tipos de datos");
            System.out.println("2. Condicionales");
            System.out.println("3. Ciclos");
            System.out.println("4. Ver mi progreso");
            System.out.println("5. Salir");
            System.out.println("================================");
            System.out.print("Selecciona una opcion: ");

            while (!teclado.hasNextInt()) {
                System.out.println("Error: debes escribir un numero.");
                teclado.nextLine();
                System.out.print("Selecciona una opcion: ");
            }

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Tema: Variables y tipos de datos");
                    break;
                case 2:
                    System.out.println("Tema: Condicionales");
                    break;
                case 3:
                    System.out.println("Tema: Ciclos");
                    break;
                case 4:
                    System.out.println("Tu progreso aparecera aqui.");
                    break;
                case 5:
                    System.out.println("Gracias por aprender Java.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 5);

        teclado.close();
    }
}
