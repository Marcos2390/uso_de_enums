
public enum Playeraccion {

    CAMINAR('W', "El jugador camina"),
    CORRER('D', "El jugador corre"),
    SALTAR('M', "El jugador salta"),
    AGACHARSE('S', "El jugador se agacha"),
    ATACAR('P', "El jugador ataca"),
    DEFENDER('L', "El jugador defiende"),
    PAUSA('0', "El jugador está en pausa");

    private final char codigo;
    private final String descripcion;

    Playeraccion(char codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    // GET METODOS
    public char getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    // METODO FROMACCION
    public static Playeraccion fromaccion(char accionCodigo) {
        for (Playeraccion accion : Playeraccion.values()) {
            if (accion.getCodigo() == accionCodigo)
                return accion;
        }
        throw new IllegalArgumentException("Acción no válida: " + accionCodigo);
    }

    public static void showMenu() {

        System.out.println("=== MENU DE ACCIONES ===");
        System.out.println("---- Adventure Combat Game ----");

        for (Playeraccion accion : Playeraccion.values()) {
            System.out.println(accion.getCodigo() + " - " + accion.getDescripcion());
        }
    }
}

/*
 * import java.util.Scanner;
 * 
 * public enum Playeraccion {
 * CAMINAR('W', "El jugador camina"),
 * CORRER('D', "El jugador corre"),
 * SALTAR('M', "El jugador salta"),
 * AGACHARSE('S', "El jugador se agacha"),
 * ATACAR('P', "El jugador ataca"),
 * DEFENDER('L', "El jugador defiende"),
 * PAUSA('0', "El jugador está en pausa");
 * 
 * /*
 * System.out.println("Ingrese el codigo de la accion del jugador (1-7):");
 * Scanner scanner = new Scanner(System.in);
 * char accionCodigo = scanner.nextInt();/*
 */

/*
 * private final char codigo;
 * private final String descripcion;
 * 
 * // Constructor del enum
 * Playeraccion(char codigo, String descripcion) {
 * this.codigo = codigo;
 * this.descripcion = descripcion;
 * }
 * 
 * public char getCodigo() {
 * return codigo;
 * }
 * 
 * public String getDescripcion() {
 * return descripcion;
 * 
 * }
 * 
 * public static Playeraccion fromaccion(char accionCodigo)
 * throws IllegalArgumentException {
 * for (Playeraccion accion : Playeraccion.values()) {
 * if (accion.getCodigo() == accionCodigo) {
 * return accion;
 * }
 * }
 * throw new IllegalArgumentException("Accion no valida: " + accionCodigo);
 * }
 * 
 * }/*
 */
