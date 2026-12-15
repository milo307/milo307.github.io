
import java.util.Scanner;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {

    static Scanner teclado = new Scanner(System.in);

    static int puntos = 0;
    static int ejerciciosCompletados = 0;
    static int respuestasCorrectas = 0;

    static boolean[] temasCompletados = new boolean[3];
    static int[] intentosPorTema = new int[3];

    static final String ARCHIVO_PROGRESO = "progreso.txt";

    public static void main(String[] args) {

        cargarProgreso();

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
                    guardarProgreso();
                    System.out.println("\nProgreso guardado correctamente.");
                    System.out.println("Gracias por aprender Java con IA.");
                    System.out.println("¡Hasta pronto!");
                    break;
            }

        } while (opcion != 5);

        teclado.close();
    }

    // MENU PRINCIPAL
    public static void mostrarMenu() {

        System.out.println("\n======================================");
        System.out.println("          JAVA APRENDE CON IA");
        System.out.println("======================================");
        System.out.println("1. Variables y tipos de datos");
        System.out.println("2. Condicionales");
        System.out.println("3. Ciclos");
        System.out.println("4. Ver mi progreso");
        System.out.println("5. Salir");
        System.out.println("======================================");
    }

    // VALIDACION DE ENTRADAS NUMERICAS
    public static int leerNumero(String mensaje, int minimo, int maximo) {

        int numero;

        while (true) {

            System.out.print(mensaje);
            String entrada = teclado.nextLine().trim();

            if (entrada.isEmpty()) {
                System.out.println("No puedes dejar la respuesta vacia.");
                continue;
            }

            try {

                numero = Integer.parseInt(entrada);

                if (numero < minimo || numero > maximo) {
                    System.out.println("Selecciona un numero entre "
                            + minimo + " y " + maximo + ".");
                    continue;
                }

                return numero;

            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Escribe un numero.");
            }
        }
    }

    // LECCION 1: VARIABLES
    public static void leccionVariables() {

        System.out.println("\n======================================");
        System.out.println("       LECCION 1: VARIABLES");
        System.out.println("======================================");

        System.out.println("\nUna variable almacena informacion.");
        System.out.println("En Java cada variable tiene un tipo de dato.");

        System.out.println("\nTipos de datos principales:");
        System.out.println("int: numeros enteros.");
        System.out.println("double: numeros decimales.");
        System.out.println("char: un caracter.");
        System.out.println("boolean: verdadero o falso.");
        System.out.println("String: texto.");

        System.out.println("\nEjemplo de codigo:");
        System.out.println("int edad = 15;");
        System.out.println("double precio = 25.5;");
        System.out.println("String nombre = \"Ana\";");

        System.out.println("\nPRACTICA:");
        System.out.println("Si tenemos int edad = 15;");
        System.out.println("¿Que resultado produce edad + 5?");
        System.out.println("1. 15");
        System.out.println("2. 20");
        System.out.println("3. 10");

        int respuesta = leerNumero("Tu respuesta: ", 1, 3);

        registrarIntento(0);

        if (respuesta == 2) {

            System.out.println("\n¡Correcto!");
            System.out.println("15 + 5 = 20.");
            System.out.println("Una variable puede utilizarse en operaciones.");

            registrarCorrecta(0);

        } else {

            System.out.println("\nRespuesta incorrecta.");
            System.out.println("La respuesta correcta es 20.");
            System.out.println("Se obtiene sumando 15 + 5.");
        }

        mostrarResultado();
    }

    // LECCION 2: CONDICIONALES
    public static void leccionCondicionales() {

        System.out.println("\n======================================");
        System.out.println("      LECCION 2: CONDICIONALES");
        System.out.println("======================================");

        System.out.println("\nLos condicionales permiten tomar decisiones.");
        System.out.println("Java utiliza if, else if y else.");

        System.out.println("\nEjemplo de codigo:");
        System.out.println("int edad = 20;");
        System.out.println("if (edad >= 18) {");
        System.out.println("    System.out.println(\"Mayor de edad\");");
        System.out.println("} else {");
        System.out.println("    System.out.println(\"Menor de edad\");");
        System.out.println("}");

        System.out.println("\nPRACTICA:");
        System.out.println("Si edad = 16 y la condicion es edad >= 18,");
        System.out.println("¿Que mensaje aparece?");
        System.out.println("1. Mayor de edad");
        System.out.println("2. Menor de edad");
        System.out.println("3. Error");

        int respuesta = leerNumero("Tu respuesta: ", 1, 3);

        registrarIntento(1);

        if (respuesta == 2) {

            System.out.println("\n¡Excelente! Respuesta correcta.");
            System.out.println("16 no es mayor ni igual a 18.");
            System.out.println("Por eso se ejecuta el bloque else.");

            registrarCorrecta(1);

        } else {

            System.out.println("\nRespuesta incorrecta.");
            System.out.println("La respuesta correcta es Menor de edad.");
            System.out.println("Porque 16 es menor que 18.");
        }

        mostrarResultado();
    }

    // LECCION 3: CICLOS
    public static void leccionCiclos() {

        System.out.println("\n======================================");
        System.out.println("          LECCION 3: CICLOS");
        System.out.println("======================================");

        System.out.println("\nLos ciclos permiten repetir instrucciones.");
        System.out.println("Java tiene tres ciclos principales:");

        System.out.println("for: repite instrucciones un numero determinado de veces.");
        System.out.println("while: repite mientras una condicion sea verdadera.");
        System.out.println("do-while: ejecuta al menos una vez.");

        System.out.println("\nEjemplo de codigo:");
        System.out.println("for (int i = 1; i <= 3; i++) {");
        System.out.println("    System.out.println(i);");
        System.out.println("}");

        System.out.println("\nPRACTICA:");
        System.out.println("¿Que numeros muestra este ciclo?");
        System.out.println("1. 1, 2, 3");
        System.out.println("2. 1, 2, 3, 4");
        System.out.println("3. 0, 1, 2");

        int respuesta = leerNumero("Tu respuesta: ", 1, 3);

        registrarIntento(2);

        if (respuesta == 1) {

            System.out.println("\n¡Muy bien! Respuesta correcta.");
            System.out.println("El ciclo comienza en 1 y termina en 3.");
            System.out.println("La condicion i <= 3 permite mostrar esos tres numeros.");

            registrarCorrecta(2);

        } else {

            System.out.println("\nRespuesta incorrecta.");
            System.out.println("La respuesta correcta es 1, 2, 3.");
            System.out.println("El ciclo termina cuando i deja de ser menor o igual a 3.");
        }

        mostrarResultado();
    }

    // REGISTRAR UN INTENTO
    public static void registrarIntento(int tema) {

        ejerciciosCompletados++;
        intentosPorTema[tema]++;

    }

    // REGISTRAR RESPUESTA CORRECTA
    public static void registrarCorrecta(int tema) {

        respuestasCorrectas++;
        puntos += 10;
        temasCompletados[tema] = true;

    }

    // RESULTADO DEL EJERCICIO
    public static void mostrarResultado() {

        System.out.println("\n--------------------------------------");
        System.out.println("RESULTADO DEL EJERCICIO");
        System.out.println("--------------------------------------");
        System.out.println("Puntos acumulados: " + puntos);
        System.out.println("Respuestas correctas: " + respuestasCorrectas);
        System.out.println("Ejercicios respondidos: " + ejerciciosCompletados);

        guardarProgreso();

        System.out.println("Progreso guardado automaticamente.");

        regresarMenu();
    }

    // MOSTRAR PROGRESO
    public static void mostrarProgreso() {

        System.out.println("\n======================================");
        System.out.println("           MI PROGRESO");
        System.out.println("======================================");

        int temasTerminados = 0;

        for (int i = 0; i < temasCompletados.length; i++) {

            if (temasCompletados[i]) {
                temasTerminados++;
            }
        }

        double porcentajeAvance = (temasTerminados / 3.0) * 100;

        double porcentajeAciertos = 0;

        if (ejerciciosCompletados > 0) {
            porcentajeAciertos =
                    (respuestasCorrectas * 100.0) / ejerciciosCompletados;
        }

        System.out.println("Puntos obtenidos: " + puntos);
        System.out.println("Ejercicios respondidos: " + ejerciciosCompletados);
        System.out.println("Respuestas correctas: " + respuestasCorrectas);

        System.out.printf("Avance general: %.1f%%\n", porcentajeAvance);
        System.out.printf("Porcentaje de aciertos: %.1f%%\n", porcentajeAciertos);

        System.out.println("\nESTADO DE LAS LECCIONES:");

        for (int i = 0; i < temasCompletados.length; i++) {

            String estado = temasCompletados[i] ? "Completada" : "Pendiente";

            System.out.println((i + 1) + ". " + nombreTema(i)
                    + " - " + estado);

            System.out.println("   Intentos: " + intentosPorTema[i]);
        }

        if (temasTerminados == 3) {
            System.out.println("\n¡Felicidades! Has completado todos los temas.");
        } else {
            System.out.println("\nSigue practicando para completar todas las lecciones.");
        }

        System.out.println("======================================");

        regresarMenu();
    }

    // NOMBRE DE CADA TEMA
    public static String nombreTema(int tema) {

        switch (tema) {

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

    // GUARDAR PROGRESO EN ARCHIVO
    public static void guardarProgreso() {

        Properties datos = new Properties();

        datos.setProperty("puntos", String.valueOf(puntos));
        datos.setProperty("ejercicios", String.valueOf(ejerciciosCompletados));
        datos.setProperty("correctas", String.valueOf(respuestasCorrectas));

        for (int i = 0; i < 3; i++) {

            datos.setProperty("tema" + i, String.valueOf(temasCompletados[i]));
            datos.setProperty("intentos" + i, String.valueOf(intentosPorTema[i]));
        }

        try (FileOutputStream archivo =
                new FileOutputStream(ARCHIVO_PROGRESO)) {

            datos.store(archivo, "Progreso de Java Aprende con IA");

        } catch (IOException e) {

            System.out.println("No se pudo guardar el progreso.");
            System.out.println("Detalle: " + e.getMessage());
        }
    }

    // RECUPERAR PROGRESO ANTERIOR
    public static void cargarProgreso() {

        Properties datos = new Properties();

        try (FileInputStream archivo =
                new FileInputStream(ARCHIVO_PROGRESO)) {

            datos.load(archivo);

            puntos = Integer.parseInt(datos.getProperty("puntos", "0"));
            ejerciciosCompletados =
                    Integer.parseInt(datos.getProperty("ejercicios", "0"));
            respuestasCorrectas =
                    Integer.parseInt(datos.getProperty("correctas", "0"));

            for (int i = 0; i < 3; i++) {

                temasCompletados[i] =
                        Boolean.parseBoolean(datos.getProperty("tema" + i, "false"));

                intentosPorTema[i] =
                        Integer.parseInt(datos.getProperty("intentos" + i, "0"));
            }

            System.out.println("Progreso anterior recuperado correctamente.");

        } catch (IOException e) {

            System.out.println("No existe un progreso anterior.");
            System.out.println("Comenzaras una nueva partida.");

        } catch (NumberFormatException e) {

            System.out.println("El archivo de progreso tiene datos incorrectos.");
            System.out.println("Se iniciara un progreso nuevo.");

            puntos = 0;
            ejerciciosCompletados = 0;
            respuestasCorrectas = 0;

            temasCompletados = new boolean[3];
            intentosPorTema = new int[3];
        }
    }

    // REGRESAR AL MENU
    public static void regresarMenu() {

        System.out.println("\nPresiona ENTER para regresar al menu.");
        teclado.nextLine();

    }
}
