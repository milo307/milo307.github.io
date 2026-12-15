
import java.util.Scanner;

public class Main {

    static Scanner teclado = new Scanner(System.in);

    static int puntos = 0;
    static int ejerciciosCompletados = 0;
    static int respuestasCorrectas = 0;

    static boolean[] temasCompletados = new boolean[3];

    public static void main(String[] args) {

        int opcion;

        System.out.println("======================================");
        System.out.println("          JAVA APRENDE CON IA");
        System.out.println("======================================");
        System.out.println("Bienvenido a tu plataforma de aprendizaje.");

        do {
            mostrarMenu();

            opcion = leerNumero("Selecciona una opcion: ", 1, 5);

            switch (opcion) {

                case 1:
                    leccionVariables();
                    break;

                case 2:
                    leccionCondicionales();
                    break;

                case 3:
                    leccionCiclos();
                    break;

                case 4:
                    mostrarProgreso();
                    break;

                case 5:
                    System.out.println("\nGracias por aprender Java con IA.");
                    System.out.println("¡Hasta pronto!");
                    break;
            }

        } while (opcion != 5);

        teclado.close();
    }

    // MENU PRINCIPAL
    public static void mostrarMenu() {

        System.out.println("\n======================================");
        System.out.println("             MENU PRINCIPAL");
        System.out.println("======================================");
        System.out.println("1. Variables y tipos de datos");
        System.out.println("2. Condicionales");
        System.out.println("3. Ciclos");
        System.out.println("4. Ver mi progreso");
        System.out.println("5. Salir");
        System.out.println("======================================");
    }

    // VALIDACION DE ENTRADAS
    public static int leerNumero(String mensaje, int minimo, int maximo) {

        while (true) {

            System.out.print(mensaje);
            String entrada = teclado.nextLine().trim();

            if (entrada.isEmpty()) {
                System.out.println("No puedes dejar la respuesta vacia.");
                continue;
            }

            try {

                int numero = Integer.parseInt(entrada);

                if (numero < minimo || numero > maximo) {
                    System.out.println("Selecciona un numero entre "
                            + minimo + " y " + maximo + ".");
                } else {
                    return numero;
                }

            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Debes escribir un numero.");
            }
        }
    }

    // LECCION 1: VARIABLES Y TIPOS DE DATOS
    public static void leccionVariables() {

        System.out.println("\n======================================");
        System.out.println("       LECCION 1: VARIABLES");
        System.out.println("======================================");

        System.out.println("\nEXPLICACION:");
        System.out.println("Una variable es un espacio de memoria");
        System.out.println("que permite almacenar informacion.");

        System.out.println("\nTIPOS DE DATOS EN JAVA:");
        System.out.println("int: almacena numeros enteros.");
        System.out.println("double: almacena numeros decimales.");
        System.out.println("char: almacena un caracter.");
        System.out.println("boolean: almacena true o false.");
        System.out.println("String: almacena texto.");

        System.out.println("\nEJEMPLO DE CODIGO:");
        System.out.println("--------------------------------------");
        System.out.println("int edad = 15;");
        System.out.println("double altura = 1.70;");
        System.out.println("char inicial = 'A';");
        System.out.println("boolean estudiante = true;");
        System.out.println("String nombre = \"Ana\";");
        System.out.println("--------------------------------------");

        System.out.println("\nPRACTICA:");
        System.out.println("Observa el siguiente codigo:");
        System.out.println("int edad = 15;");
        System.out.println("System.out.println(edad + 5);");

        System.out.println("\n¿Que resultado mostrara?");
        System.out.println("1. 10");
        System.out.println("2. 20");
        System.out.println("3. 155");

        int respuesta = leerNumero("Tu respuesta: ", 1, 3);

        ejerciciosCompletados++;
        temasCompletados[0] = true;

        if (respuesta == 2) {
            puntos += 10;
            respuestasCorrectas++;

            System.out.println("\n¡Correcto! Ganaste 10 puntos.");
            System.out.println("15 + 5 = 20.");
            System.out.println("La variable edad contiene el valor 15.");

        } else {
            System.out.println("\nRespuesta incorrecta.");
            System.out.println("La respuesta correcta es 20.");
            System.out.println("Java suma el valor de edad (15) mas 5.");
        }
    }

    // LECCION 2: CONDICIONALES
    public static void leccionCondicionales() {

        System.out.println("\n======================================");
        System.out.println("       LECCION 2: CONDICIONALES");
        System.out.println("======================================");

        System.out.println("\nEXPLICACION:");
        System.out.println("Los condicionales permiten tomar decisiones");
        System.out.println("en un programa dependiendo de una condicion.");

        System.out.println("\nESTRUCTURAS PRINCIPALES:");
        System.out.println("if: ejecuta codigo si una condicion es verdadera.");
        System.out.println("else: ejecuta codigo si la condicion es falsa.");
        System.out.println("else if: permite evaluar otra condicion.");

        System.out.println("\nEJEMPLO DE CODIGO:");
        System.out.println("--------------------------------------");
        System.out.println("int edad = 18;");
        System.out.println("");
        System.out.println("if (edad >= 18) {");
        System.out.println("    System.out.println(\"Eres mayor de edad\");");
        System.out.println("} else {");
        System.out.println("    System.out.println(\"Eres menor de edad\");");
        System.out.println("}");
        System.out.println("--------------------------------------");

        System.out.println("\nPRACTICA:");
        System.out.println("Analiza este codigo:");
        System.out.println("int edad = 16;");
        System.out.println("if (edad >= 18) {");
        System.out.println("    System.out.println(\"Adulto\");");
        System.out.println("} else {");
        System.out.println("    System.out.println(\"Menor\");");
        System.out.println("}");

        System.out.println("\n¿Que mostrara el programa?");
        System.out.println("1. Adulto");
        System.out.println("2. Menor");
        System.out.println("3. Ninguno");

        int respuesta = leerNumero("Tu respuesta: ", 1, 3);

        ejerciciosCompletados++;
        temasCompletados[1] = true;

        if (respuesta == 2) {
            puntos += 10;
            respuestasCorrectas++;

            System.out.println("\n¡Excelente! Ganaste 10 puntos.");
            System.out.println("La edad es 16 y no cumple la condicion");
            System.out.println("edad >= 18. Por eso se ejecuta else.");

        } else {
            System.out.println("\nRespuesta incorrecta.");
            System.out.println("La respuesta correcta es Menor.");
            System.out.println("Como 16 es menor que 18, se ejecuta else.");
        }
    }

    // LECCION 3: CICLOS
    public static void leccionCiclos() {

        System.out.println("\n======================================");
        System.out.println("           LECCION 3: CICLOS");
        System.out.println("======================================");

        System.out.println("\nEXPLICACION:");
        System.out.println("Los ciclos permiten repetir instrucciones");
        System.out.println("varias veces sin escribirlas nuevamente.");

        System.out.println("\nTIPOS DE CICLOS:");
        System.out.println("for: repite instrucciones un numero determinado de veces.");
        System.out.println("while: repite mientras una condicion sea verdadera.");
        System.out.println("do-while: ejecuta al menos una vez y despues verifica.");

        System.out.println("\nEJEMPLO DE CODIGO:");
        System.out.println("--------------------------------------");
        System.out.println("for (int i = 1; i <= 3; i++) {");
        System.out.println("    System.out.println(i);");
        System.out.println("}");
        System.out.println("--------------------------------------");

        System.out.println("\nExplicacion:");
        System.out.println("El ciclo comienza en 1.");
        System.out.println("Se repite mientras i sea menor o igual a 3.");
        System.out.println("En cada repeticion, i aumenta una unidad.");

        System.out.println("\nPRACTICA:");
        System.out.println("¿Que numeros mostrara el siguiente ciclo?");
        System.out.println("for (int i = 1; i <= 3; i++) {");
        System.out.println("    System.out.println(i);");
        System.out.println("}");

        System.out.println("\nSelecciona la respuesta:");
        System.out.println("1. 1, 2, 3");
        System.out.println("2. 1, 2, 3, 4");
        System.out.println("3. 3, 2, 1");

        int respuesta = leerNumero("Tu respuesta: ", 1, 3);

        ejerciciosCompletados++;
        temasCompletados[2] = true;

        if (respuesta == 1) {
            puntos += 10;
            respuestasCorrectas++;

            System.out.println("\n¡Muy bien! Ganaste 10 puntos.");
            System.out.println("El ciclo muestra 1, 2 y 3.");
            System.out.println("Cuando i llega a 4, la condicion es falsa.");

        } else {
            System.out.println("\nRespuesta incorrecta.");
            System.out.println("La respuesta correcta es 1, 2, 3.");
            System.out.println("El ciclo se detiene cuando i deja de ser");
            System.out.println("menor o igual a 3.");
        }
    }

    // CONSULTA DEL PROGRESO
    public static void mostrarProgreso() {

        System.out.println("\n======================================");
        System.out.println("             MI PROGRESO");
        System.out.println("======================================");

        System.out.println("Puntos obtenidos: " + puntos);
        System.out.println("Ejercicios respondidos: " + ejerciciosCompletados);
        System.out.println("Respuestas correctas: " + respuestasCorrectas);

        System.out.println("\nESTADO DE LAS LECCIONES:");

        for (int i = 0; i < temasCompletados.length; i++) {

            System.out.print((i + 1) + ". ");

            if (temasCompletados[i]) {
                System.out.println("Completada - " + obtenerNombreTema(i));
            } else {
                System.out.println("Pendiente - " + obtenerNombreTema(i));
            }
        }

        System.out.println("\n======================================");

        if (ejerciciosCompletados == 0) {
            System.out.println("Todavia no has realizado ejercicios.");
        } else if (ejerciciosCompletados == 3
                && respuestasCorrectas == 3) {
            System.out.println("¡Felicidades! Completaste todas las lecciones.");
        } else {
            System.out.println("Sigue practicando para mejorar tu resultado.");
        }
    }

    // OBTIENE EL NOMBRE DE CADA TEMA
    public static String obtenerNombreTema(int indice) {

        switch (indice) {
            case 0:
                return "Variables y tipos de datos";
            case 1:
                return "Condicionales";
            case 2:
                return "Ciclos";
            default:
                return "Tema desconocido";
        }
    }
}
