public class HashLoadFactorRehash {

    static int tamano = 7;
    static int[] tabla;
    static int n = 0; // numero de elementos insertados
    static final double UMBRAL = 0.75;

    public static void main(String[] args) {
        tabla = inicializarTabla(tamano);

        int[] valores = {2, 9, 16, 23, 4, 11};

        for (int valor : valores) {
            insertar(valor);
            double alpha = (double) n / tamano;
            System.out.printf("Factor de carga actual: alpha = %d/%d = %.3f%n", n, tamano, alpha);

            if (alpha > UMBRAL) {
                System.out.println(">>> alpha supero " + UMBRAL + " -> se requiere REHASHING <<<");
                rehash();
            }
            System.out.println();
        }

        System.out.println("=== ESTADO FINAL DE LA TABLA ===");
        mostrarTabla();
    }

    static int[] inicializarTabla(int tam) {
        int[] t = new int[tam];
        for (int i = 0; i < tam; i++) t[i] = -1;
        return t;
    }

    static int h(int x, int tam) {
        return x % tam;
    }

    static void insertar(int valor) {
        int indiceOriginal = h(valor, tamano);
        int i = 0;
        int indice = indiceOriginal;
        while (tabla[indice] != -1) {
            i++;
            indice = (indiceOriginal + i) % tamano;
        }
        tabla[indice] = valor;
        n++;
        System.out.println("Insertado " + valor + " (h=" + indiceOriginal + ") en indice " + indice +
                (i > 0 ? " (tras " + i + " colision(es))" : ""));
    }

    static void rehash() {
        System.out.println("\n--- Estado de la tabla ANTES del rehashing (tamano " + tamano + ") ---");
        mostrarTabla();

        int nuevoTamano = siguientePrimo(tamano * 2);
        System.out.println("Nuevo tamano de tabla (siguiente primo): " + nuevoTamano);

        int[] tablaVieja = tabla;
        int tamanoViejo = tamano;

        tamano = nuevoTamano;
        tabla = inicializarTabla(tamano);
        n = 0;

        System.out.println("Reinsertando elementos en la nueva tabla:");
        for (int i = 0; i < tamanoViejo; i++) {
            if (tablaVieja[i] != -1) {
                insertar(tablaVieja[i]);
            }
        }

        System.out.println("\n--- Estado de la tabla DESPUES del rehashing (tamano " + tamano + ") ---");
        mostrarTabla();
    }

    static int siguientePrimo(int desde) {
        int candidato = desde;
        while (!esPrimo(candidato)) {
            candidato++;
        }
        return candidato;
    }

    static boolean esPrimo(int num) {
        if (num < 2) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    static void mostrarTabla() {
        for (int i = 0; i < tamano; i++) {
            String contenido = (tabla[i] == -1) ? "vacia" : String.valueOf(tabla[i]);
            System.out.println("  Indice " + i + ": " + contenido);
        }
    }
}
