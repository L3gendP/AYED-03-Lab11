public class HashProbingComparison {

    static final int TAMANO = 7; // tamano de la tabla

    public static void main(String[] args) {
        int[] valores = {10, 17, 24, 31, 4};

        System.out.println("==================================");
        System.out.println(" SONDEO LINEAL: (h(x) + i) % 7");
        System.out.println("==================================");
        int[] tablaLineal = inicializarTabla();
        int totalSaltosLineal = 0;
        for (int valor : valores) {
            totalSaltosLineal += insertarLineal(tablaLineal, valor);
        }
        mostrarTabla(tablaLineal);
        System.out.println("Total de saltos por colision (lineal): " + totalSaltosLineal);

        System.out.println("\n==================================");
        System.out.println(" SONDEO CUADRATICO: (h(x) + i^2) % 7");
        System.out.println("==================================");
        int[] tablaCuadratica = inicializarTabla();
        int totalSaltosCuadratico = 0;
        for (int valor : valores) {
            totalSaltosCuadratico += insertarCuadratico(tablaCuadratica, valor);
        }
        mostrarTabla(tablaCuadratica);
        System.out.println("Total de saltos por colision (cuadratico): " + totalSaltosCuadratico);

        System.out.println("\n==================================");
        System.out.println(" COMPARACION FINAL");
        System.out.println("==================================");
        System.out.println("Saltos totales sondeo lineal:     " + totalSaltosLineal);
        System.out.println("Saltos totales sondeo cuadratico:  " + totalSaltosCuadratico);
        if (totalSaltosCuadratico < totalSaltosLineal) {
            System.out.println("=> El sondeo cuadratico tuvo menos saltos por colision.");
        } else if (totalSaltosLineal < totalSaltosCuadratico) {
            System.out.println("=> El sondeo lineal tuvo menos saltos por colision.");
        } else {
            System.out.println("=> Ambos metodos tuvieron el mismo numero de saltos.");
        }
    }

    static int[] inicializarTabla() {
        int[] tabla = new int[TAMANO];
        for (int i = 0; i < TAMANO; i++) {
            tabla[i] = -1;
        }
        return tabla;
    }

    static int h(int x) {
        return x % TAMANO;
    }

    // Insercion con sondeo lineal. Retorna el numero de saltos (colisiones) ocurridos.
    static int insertarLineal(int[] tabla, int valor) {
        int indiceOriginal = h(valor);
        int i = 0;
        int indice = indiceOriginal;
        int saltos = 0;

        while (tabla[indice] != -1) {
            System.out.println("  Colision insertando " + valor + " en indice " + indice +
                    " (ocupado por " + tabla[indice] + ")");
            i++;
            saltos++;
            indice = (indiceOriginal + i) % TAMANO;
        }

        tabla[indice] = valor;
        System.out.println("Valor " + valor + " (h=" + indiceOriginal + ") insertado en indice "
                + indice + " tras " + saltos + " salto(s)");
        return saltos;
    }

    // Insercion con sondeo cuadratico. Retorna el numero de saltos (colisiones) ocurridos.
    static int insertarCuadratico(int[] tabla, int valor) {
        int indiceOriginal = h(valor);
        int i = 0;
        int indice = indiceOriginal;
        int saltos = 0;

        while (tabla[indice] != -1) {
            System.out.println("  Colision insertando " + valor + " en indice " + indice +
                    " (ocupado por " + tabla[indice] + ")");
            i++;
            saltos++;
            indice = (indiceOriginal + i * i) % TAMANO;
        }

        tabla[indice] = valor;
        System.out.println("Valor " + valor + " (h=" + indiceOriginal + ") insertado en indice "
                + indice + " tras " + saltos + " salto(s)");
        return saltos;
    }

    static void mostrarTabla(int[] tabla) {
        System.out.println("\nEstado final de la tabla:");
        for (int i = 0; i < TAMANO; i++) {
            String contenido = (tabla[i] == -1) ? "vacia" : String.valueOf(tabla[i]);
            System.out.println("  Indice " + i + ": " + contenido);
        }
        System.out.println();
    }
}
