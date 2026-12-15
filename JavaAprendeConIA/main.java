
import java.util.Scanner;

public class Main {

    static Scanner teclado = new Scanner(System.in);

    static int puntos = 0;
    static int ejerciciosCompletados = 0;

    public static void main(String[] args) {

        int opcion;

        do {
            mostrarMenu();
            opcion = leerNumero();

            switch (opcion) {

                case 1:
                    leccionVariables();
                    break;

                case 2:
                    System.out.println("\nLa leccion de condicionales estara disponible pronto.");
                    break;

                case 3:
                    System.out.println("\nLa leccion de ciclos estara disponible pronto.");
                    break;

                case 4:
                    mostrarProgreso();
                    break;

                case 5:
                    System.out.println("\nGracias por aprender Java.");
                    System.out.println("Puntos obtenidos: " + puntos);
                    break;

                default:
                    System.out.println("\nOpcion no valida. Intenta nuevamente.");
            }

        } while (opcion != 5);

        teclado.close();
    }

    // Muestra las opciones principales del programa.
    public static void mostrarMenu() {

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
    }

    // Evita errores cuando el usuario escribe letras.
    public static int leerNumero() {

        while (!teclado.hasNextInt()) {

            System.out.println("Error: debes escribir un numero.");
            teclado.nextLine();
            System.out.print("Intenta nuevamente: ");
        }

        int numero = teclado.nextInt();
        teclado.nextLine();

        return numero;
    }

    // Primera leccion educativa.
    public static void leccionVariables() {

        System.out.println("\n================================");
        System.out.println("   LECCION 1: VARIABLES");
        System.out.println("================================");

        System.out.println("\n¿Que es una variable?");
        System.out.println("Una variable es un espacio de memoria");
        System.out.println("que permite almacenar informacion.");

        System.out.println("\nTIPOS DE DATOS EN JAVA");

        System.out.println("int: almacena numeros enteros.");
        System.out.println("double: almacena numeros decimales.");
        System.out.println("char: almacena un caracter.");
        System.out.println("boolean: almacena verdadero o falso.");
        System.out.println("String: almacena texto.");

        System.out.println("\nEJEMPLO DE CODIGO:");

        System.out.println("int edad = 18;");
        System.out.println("double precio = 25.50;");
        System.out.println("char inicial = 'A';");
        System.out.println("boolean activo = true;");
        System.out.println("String nombre = \"Carlos\";");

        System.out.println("\n¿COMO FUNCIONA?");
        System.out.println("int edad = 18;");
        System.out.println("int indica el tipo de dato.");
        System.out.println("edad es el nombre de la variable.");
        System.out.println("18 es el valor almacenado.");

        System.out.println("\n================================");
        System.out.println("         PRACTICA 1");
        System.out.println("================================");

        System.out.println("Observa este codigo:");
        System.out.println("int edad = 15;");
        System.out.println("System.out.println(edad + 5);");

        System.out.println("\n¿Que numero aparecera en pantalla?");
        System.out.println("1. 15");
        System.out.println("2. 20");
        System.out.println("3. 5");

        System.out.print("\nTu respuesta: ");

        int respuesta = leerNumero();

        if (respuesta == 2) {

            System.out.println("\n¡Correcto! Excelente trabajo.");
            System.out.println("Java suma el valor de edad (15) mas 5.");
            System.out.println("El resultado es 20.");

            puntos += 10;
            ejerciciosCompletados++;

        } else {

            System.out.println("\nRespuesta incorrecta.");
            System.out.println("La respuesta correcta era la opcion 2.");
            System.out.println("Porque 15 + 5 = 20.");
            ejerciciosCompletados++;
        }

        System.out.println("\nPuntos obtenidos en esta actividad: "
                + (respuesta == 2 ? 10 : 0));

        System.out.println("Presiona Enter para regresar al menu.");
        teclado.nextLine();
    }

    // Muestra los resultados del estudiante.
    public static void mostrarProgreso() {

        System.out.println("\n================================");
        System.out.println("       MI PROGRESO");
        System.out.println("================================");

        System.out.println("Puntos acumulados: " + puntos);
        System.out.println("Ejercicios completados: "
                + ejerciciosCompletados);

        System.out.println("================================");
    }
}
