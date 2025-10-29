import java.util.Scanner;

public class Main {

    static int energy = 100; // Energia inicial del jugador
    static int health = 100; // Salud inicial del jugador
    static boolean isRunning = false; // Estado (si el jugador esta corriendoo no)

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean runningGame = true;

        while (runningGame) {
            // Mostrar menú
            Playeraccion.showMenu();
            System.out.print("\nIngrese el código de la acción (0 para PAUSA / salir): ");
            System.out.println(art);
            char opcion = sc.next().toUpperCase().charAt(0); // acepta mayúsculas y minúsculas

            try {
                Playeraccion accionElegida = Playeraccion.fromaccion(opcion);

                if (accionElegida == Playeraccion.PAUSA) {
                    System.out.println("Game Paused. ¡Hasta luego!");
                    runningGame = false; // rompe el bucle y termina el juego
                } else {
                    System.out.println("\nHas elegido: " + accionElegida.getDescripcion());
                    processAction(accionElegida);
                    System.out.println("\n--- ESTADO DEL JUGADOR ---");

                    System.out.println("Energy: " + energy + " | Health: " + health);
                }

            } catch (IllegalArgumentException e) { // Manejo de accion no valida
                System.out.println(e.getMessage());
            }

            System.out.println("-----------------------");

            String art = """
                              >)                                                 (<
                    0[########[]====================-  ACG  -====================[]########]0
                              >)                                                 (<
                    """;
            System.out.println(art);

            System.out.println("-----------------------"); // línea vacía para separar
            // rondas
        }

        sc.close();
    }

    private static void processAction(Playeraccion action) {
        switch (action) {
            case CAMINAR:
                walk();
                break;
            case CORRER:
                run();
                break;
            case SALTAR:
                jump();
                break;
            case AGACHARSE:
                crouch();
                break;
            case ATACAR:
                attack();
                break;
            case DEFENDER:
                defend();
                break;
            default:
                System.out.println("Acción no reconocida");
                break;
        }
    }

    private static void walk() {
        System.out.println("You are walking slowly."); // Esta caminando despacio
        energy -= 1;
        isRunning = false;
    }

    private static void run() {
        if (energy < 5) {
            System.out.println("Not enough energy to run!"); // no hay sufiiciente energia para correr
            return;
        }
        System.out.println("You are running!"); // Esta corriendo
        energy -= 5;
        isRunning = true;
    }

    private static void jump() {
        if (!isRunning) {
            System.out.println("You can only jump while running!"); // Solo puede saltar si esta corriendo
            return;
        }
        if (energy < 20) {
            System.out.println("Not enough energy to jump!"); // No hay suficiente energia para saltar
            return;
        }
        System.out.println("You jumped over an obstacle successfully!"); // salto exitoso
        energy -= 20;
    }

    private static void crouch() {
        if (isRunning) {
            System.out.println("You cannot crouch while running!"); // No puede agacarse mientras corre
            return;
        }
        System.out.println("You crouched to avoid obstacles."); // Se agacha para evitar obstaculos
        energy -= 2;
    }

    private static void attack() {
        if (isRunning) {
            System.out.println("You cannot attack while running!"); // No puede atacar mientras corre
            return;
        }
        System.out.println("You attacked and caused 20 damage!"); // Ataca y causa 20 de daño
        energy -= 10;
    }

    private static void defend() {
        if (isRunning) {
            System.out.println("You cannot defend while running!"); // No puede defenderse mientras corre
            return;
        }
        System.out.println("You defended! Health increased by 5"); // Se defiende y aumenta su salud en 5
        health += 5;
    }
}
/*
 * import java.util.Scanner;
 * import java.util.ArrayList;
 * public class Main {
 * 
 * 
 * static int energy = 100;
 * static int health = 100;
 * 
 * public static void main(String[] args) {
 * Scanner sc = new Scanner(System.in);
 * 
 * System.out.println("=== MENÚ DE ACCIONES ===");
 * for (Playeraccion accion : Playeraccion.values()) {
 * System.out.println(accion.getCodigo() + " - " + accion.getDescripcion());
 * }
 * 
 * System.out.print("\nIngrese el código de la acción: ");
 * char opcion = sc.next().charAt(0);
 * 
 * try {
 * Playeraccion accionElegida = Playeraccion.fromaccion(opcion);
 * System.out.println("Has elegido: " + accionElegida.getDescripcion());
 * } catch (IllegalArgumentException e) {
 * System.out.println(e.getMessage());
 * }
 * 
 * sc.close();
 * }
 * }
 * 
 * 
 * 
 * public static void main(String[] args) {
 * //Scanner scanner = new Scanner(System.in);
 * 
 * // Mostrar menú usando el enum
 * Playeraccion.showMenu();
 * System.out.println("Choose an action:");
 * String userInput = sc.nextLine().toUpperCase();
 * 
 * try {
 * Playeraccion action = Playeraccion.valueOf(userInput);
 * processAction(action);
 * } catch (IllegalArgumentException e) {
 * System.out.println("Invalid option. Please choose a valid action.");
 * }
 * 
 * scanner.close();
 * }
 * 
 * // 2 Método que usa switch con enum
 * private static void processAction(Playeraccion action) {
 * switch (action) {
 * case CAMINAR:
 * walk();
 * break;
 * case ATACAR:
 * attack();
 * break;
 * case DEFENDER:
 * defend();
 * break;
 * case CORRER:
 * run();
 * break;
 * case SALTAR:
 * jump();
 * break;
 * case AGACHARSE:
 * crouch();
 * break;
 * case PAUSA:
 * System.out.println("Game Paused ");
 * break;
 * default:
 * System.out.println("Action not recognized.");
 * break;
 * }
 * }
 * 
 * // 3 Distintos comportamientos
 * private static void attack() {
 * int damage = 20;
 * energy -= 10;
 * System.out.println("You attacked and caused " + damage + " damage!");
 * System.out.println("Energy remaining: " + energy);
 * }
 * 
 * private static void defend() {
 * health += 5;
 * System.out.println("You defended! Health increased to: " + health);
 * }
 * private static void crouch() {
 * System.out.println("You crouched to avoid obstacles.");
 * // Opcional: puedes reducir energía un poco
 * energy -= 2;
 * System.out.println("Energy remaining: " + energy);
 * }
 * private static void walk() {
 * System.out.println("You are walking slowly.");
 * // Gasta muy poca energía
 * energy -= 1;
 * System.out.println("Energy remaining: " + energy);
 * }
 * 
 * private static void run() {
 * energy -= 5;
 * System.out.println("You ran away! Energy remaining: " + energy);
 * }
 * 
 * private static void jump() {
 * if (energy >= 20) {
 * System.out.println("You jumped over an obstacle successfully!");
 * energy -= 20;
 * } else {
 * System.out.println("Not enough energy to jump!");
 * }
 * System.out.println("Energy remaining: " + energy);
 * }
 * /*
 */
