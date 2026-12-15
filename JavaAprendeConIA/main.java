
import java.util.Scanner;

public class Main {

    static Scanner teclado = new Scanner(System.in);

    static int puntos = 0;
    static int ejerciciosCompletados = 0;
    static int respuestasCorrectas = 0;

    static boolean[] temasCompletados = new boolean[3];

    public static void main(String[] args) {

        int opcion;

        System.out.println("================================");
        System.out.println("       JAVA APRENDE CON IA");
        System.out.println("================================");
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

        System.out.println("\n================================");
        System.out.println("          MENU PRINCIPAL");
        System.out.println("================================");
        System.out.println("1. Variables y tipos de datos");
        System.out.println("2. Condicionales");
        System.out.println("3. Ciclos");
        System.out.println("4. Ver mi progreso");
        System.out.println("5. Salir");
        System.out.println("================================");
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
                System.out.println("Entrada invalida. Escribe un numero.");
            }
        }
    }

    // LECCION 1: VARIABLES Y TIPOS DE DATOS
    public static void leccionVariables() {

        System.out.println("\n================================");
        System.out.println("       LECCION 1: VARIABLES");
        System.out.println("================================");

        System.out.println("\n¿Que es una variable?");
        System.out.println("Una variable es un espacio de memoria");
        System.out.println("donde podemos almacenar informacion.");

        System.out.println("\nTIPOS DE DATOS:");
        System.out.println("int: almacena numeros enteros.");
        System.out.println("double: almacena numeros decimales.");
        System.out.println("char: almacena un caracter.");
        System.out.println("boolean: almacena true o false.");
        System.out.println("String: almacena texto.");

        System.out.println("\nEJEMPLO DE CODIGO:");
        System.out.println("int edad = 15;");
        System.out.println("double altura = 1.70;");
        System.out.println("char inicial = 'A';");
        System.out.println("boolean estudiante = true;");
        System.out.println("String nombre = \"Ana\";");

        System.out.println("\nPRACTICA 1");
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
            System.out.println("Java suma 15 + 5 y muestra 20.");

        } else {

            System.out.println("\nRespuesta incorrecta.");
            System.out.println("La respuesta correcta era la opcion 2.");
            System.out.println("15 + 5 = 20.");
        }

        regresarMenu();
    }

    // LECCION 2: CONDICIONALES
    public static void leccionCondicionales() {

        System.out.println("\n================================");
        System.out.println("     LECCION 2: CONDICIONALES");
        System.out.println("================================");

        System.out.println("\n¿Que son los condicionales?");
        System.out.println("Son instrucciones que permiten tomar");
        System.out.println("decisiones dependiendo de una condicion.");

        System.out.println("\nTIPOS DE CONDICIONALES:");

        System.out.println("\n1. IF");
        System.out.println("Ejecuta codigo cuando una condicion es verdadera.");

        System.out.println("\n2. ELSE IF");
        System.out.println("Permite comprobar otra condicion.");

        System.out.println("\n3. ELSE");
        System.out.println("Se ejecuta cuando las condiciones anteriores");
        System.out.println("no se cumplen.");

        System.out.println("\nEJEMPLO DE CODIGO:");
        System.out.println("int edad = 18;");
        System.out.println("if (edad >= 18) {");
        System.out.println("    System.out.println(\"Mayor de edad\");");
        System.out.println("} else {");
        System.out.println("    System.out.println(\"Menor de edad\");");
        System.out.println("}");

        System.out.println("\n¿COMO FUNCIONA?");
        System.out.println("Java comprueba si edad es mayor o igual a 18.");
        System.out.println("Si es verdadero, ejecuta el primer bloque.");
        System.out.println("Si es falso, ejecuta el bloque else.");

        System.out.println("\n================================");
        System.out.println("          PRACTICA 2");
        System.out.println("================================");

        System.out.println("int edad = 16;");
        System.out.println("if (edad >= 18) {");
        System.out.println("    System.out.println(\"Adulto\");");
        System.out.println("} else {");
        System.out.println("    System.out.println(\"Menor\");");
        System.out.println("}");

        System.out.println("\n¿Que mensaje aparecera?");
        System.out.println("1. Adulto");
        System.out.println("2. Menor");
        System.out.println("3. Ninguno");

        int respuesta = leerNumero("Tu respuesta: ", 1, 3);

        ejerciciosCompletados++;
        temasCompletados[1] = true;

        if (respuesta == 2) {

            puntos += 10;
            respuestasCorrectas++;

            System.out.println("\n¡Correcto! Ganaste 10 puntos.");
            System.out.println("16 no cumple la condicion edad >= 18.");
            System.out.println("Por eso se ejecuta el bloque else.");

        } else {

            System.out.println("\nRespuesta incorrecta.");
            System.out.println("La respuesta correcta era la opcion 2.");
            System.out.println("Porque 16 es menor que 18.");
        }

        regresarMenu();
    }

    // LECCION 3: CICLOS
    public static void leccionCiclos() {

        System.out.println("\n================================");
        System.out.println("          LECCION 3: CICLOS");
        System.out.println("================================");

        System.out.println("\n¿Que son los ciclos?");
        System.out.println("Son estructuras que permiten repetir");
        System.out.println("instrucciones varias veces.");

        System.out.println("\nTIPOS DE CICLOS:");

        System.out.println("\n1. FOR");
        System.out.println("Se utiliza cuando conocemos cuantas veces");
        System.out.println("queremos repetir una instruccion.");

        System.out.println("\n2. WHILE");
        System.out.println("Repite instrucciones mientras una condicion");
        System.out.println("sea verdadera.");

        System.out.println("\n3. DO-WHILE");
        System.out.println("Ejecuta las instrucciones al menos una vez");
        System.out.println("y despues comprueba la condicion.");

        System.out.println("\nEJEMPLO DE CODIGO:");
        System.out.println("for (int i = 1; i <= 3; i++) {");
        System.out.println("    System.out.println(i);");
        System.out.println("}");

        System.out.println("\n¿COMO FUNCIONA?");
        System.out.println("1. La variable i comienza en 1.");
        System.out.println("2. Comprueba si i <= 3.");
        System.out.println("3. Imprime el valor de i.");
        System.out.println("4. Aumenta i en uno.");
        System.out.println("5. Se detiene cuando la condicion es falsa.");

        System.out.println("\n================================");
        System.out.println("           PRACTICA 3");
        System.out.println("================================");

        System.out.println("Observa este codigo:");
        System.out.println("for (int i = 1; i <= 3; i++) {");
        System.out.println("    System.out.println(i);");
        System.out.println("}");

        System.out.println("\n¿Que numeros apareceran en pantalla?");
        System.out.println("1. 1, 2, 3");
        System.out.println("2. 1, 2, 3, 4");
        System.out.println("3. 3, 2, 1");

        int respuesta = leerNumero("Tu respuesta: ", 1, 3);

        ejerciciosCompletados++;
        temasCompletados[2] = true;

        if (respuesta == 1) {

            puntos += 10;
            respuestasCorrectas++;

            System.out.println("\n¡Correcto! Ganaste 10 puntos.");
            System.out.println("El ciclo imprime 1, 2 y 3.");
            System.out.println("Cuando i vale 4, la condicion es falsa.");

        } else {

            System.out.println("\nRespuesta incorrecta.");
            System.out.println("La respuesta correcta era la opcion 1.");
            System.out.println("El ciclo imprime 1, 2 y 3.");
        }

        regresarMenu();
    }

    // MOSTRAR EL PROGRESO DEL ESTUDIANTE
    public static void mostrarProgreso() {

        System.out.println("\n================================");
        System.out.println("           MI PROGRESO");
        System.out.println("================================");

        System.out.println("Puntos obtenidos: " + puntos);
        System.out.println("Ejercicios respondidos: " + ejerciciosCompletados);
        System.out.println("Respuestas correctas: " + respuestasCorrectas);

        System.out.println("\nESTADO DE LAS LECCIONES:");

        for (int i = 0; i < temasCompletados.length; i++) {

            System.out.print((i + 1) + ". ");

            if (temasCompletados[i]) {
                System.out.println("Completada");
            } else {
                System.out.println("Pendiente");
            }
        }

        if (ejerciciosCompletados == 3
                && respuestasCorrectas == 3) {

            System.out.println("\n¡Felicidades!");
            System.out.println("Completaste todas las lecciones correctamente.");

        } else {

            System.out.println("\nSigue practicando para mejorar tu resultado.");
        }

        regresarMenu();
    }

    // REGRESAR AL MENU
    public static void regresarMenu() {

        System.out.println("\nPresiona Enter para regresar al menu.");
        teclado.nextLine();
    }
}
