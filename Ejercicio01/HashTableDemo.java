public class HashTableDemo {

    static final int TAMANO = 11; // numero primo
    static int[] tabla = new int[TAMANO];

    public static void main(String[] args) {
        // Inicializar tabla con -1 (posicion vacia)
        for (int i = 0; i < TAMANO; i++) {
            tabla[i] = -1;
        }

        int[] valores = {3, 14, 25, 36, 47, 58};

        for (int valor : valores) {
            insertar(valor);
        }

        mostrarTabla();
    }

    // Funcion hash
    static int h(int x) {
        return x % TAMANO;
    }

    // Insercion con manejo de colisiones por sondeo lineal
    static void insertar(int valor) {
        int indiceOriginal = h(valor);
        int indice = indiceOriginal;
        int intentos = 0;

        while (tabla[indice] != -1 && intentos < TAMANO) {
            System.out.println("Colision: " + valor + " -> indice " + indice +
                    " ocupado por " + tabla[indice] + ". Probando siguiente...");
            indice = (indice + 1) % TAMANO; // sondeo lineal
            intentos++;
        }

        if (intentos == TAMANO) {
            System.out.println("Tabla llena, no se pudo insertar " + valor);
            return;
        }

        tabla[indice] = valor;
        System.out.println("Valor " + valor + " -> h(x)=" + indiceOriginal +
                " insertado en indice " + indice);
    }

    static void mostrarTabla() {
        System.out.println("\nTabla hash final:");
        for (int i = 0; i < TAMANO; i++) {
            String contenido = (tabla[i] == -1) ? "vacia" : String.valueOf(tabla[i]);
            System.out.println("Indice " + i + ": " + contenido);
        }
    }
}