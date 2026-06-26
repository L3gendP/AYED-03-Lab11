import java.util.LinkedList;

public class SessionCache {

    static class Session {
        String token;
        String username;
        String role;
        long expiresAt; 

        Session(String token, String username, String role, long expiresAt) {
            this.token = token;
            this.username = username;
            this.role = role;
            this.expiresAt = expiresAt;
        }

        @Override
        public String toString() {
            return "Session{token='" + token + "', username='" + username +
                    "', role='" + role + "', expiresAt=" + expiresAt + "}";
        }
    }

    private final int tamano;
    private final LinkedList<Session>[] tabla;
    private int cantidadSesiones; 

    @SuppressWarnings("unchecked")
    public SessionCache(int tamano) {
        this.tamano = tamano;
        this.tabla = new LinkedList[tamano];
        for (int i = 0; i < tamano; i++) {
            this.tabla[i] = new LinkedList<>();
        }
        this.cantidadSesiones = 0;
    }

    private int h(String token) {
        return Math.abs(token.hashCode()) % tamano;
    }


    public void login(String token, String username, String role, long ttlMs) {
        int indice = h(token);
        long expiresAt = System.currentTimeMillis() + ttlMs;

        tabla[indice].removeIf(s -> s.token.equals(token));

        Session nueva = new Session(token, username, role, expiresAt);
        tabla[indice].add(nueva);
        cantidadSesiones++;
        System.out.println("[login] Sesion creada para '" + username + "' (token=" + token +
                ") en indice " + indice + ", expira en " + ttlMs + " ms");
    }

    public Session validate(String token) {
        int indice = h(token);
        long ahora = System.currentTimeMillis();

        for (Session s : tabla[indice]) {
            if (s.token.equals(token)) {
                if (s.expiresAt >= ahora) {
                    System.out.println("[validate] Token " + token + " VALIDO -> usuario '" +
                            s.username + "', rol '" + s.role + "'");
                    return s;
                } else {
                    System.out.println("[validate] Token " + token + " EXPIRADO (expiresAt=" +
                            s.expiresAt + ", ahora=" + ahora + ")");
                    return null;
                }
            }
        }
        System.out.println("[validate] Token " + token + " NO ENCONTRADO en el cache");
        return null;
    }

    public void logout(String token) {
        int indice = h(token);
        boolean eliminado = tabla[indice].removeIf(s -> s.token.equals(token));
        if (eliminado) {
            cantidadSesiones--;
            System.out.println("[logout] Sesion con token " + token + " eliminada del indice " + indice);
        } else {
            System.out.println("[logout] No se encontro sesion con token " + token);
        }
    }

    public void cleanExpired() {
        long ahora = System.currentTimeMillis();
        int eliminadas = 0;
        for (int i = 0; i < tamano; i++) {
            int antes = tabla[i].size();
            tabla[i].removeIf(s -> s.expiresAt < ahora);
            int despues = tabla[i].size();
            eliminadas += (antes - despues);
        }
        cantidadSesiones -= eliminadas;
        System.out.println("[cleanExpired] Sesiones expiradas eliminadas: " + eliminadas);
    }

    public int contarSesionesActivas() {
        int total = 0;
        for (int i = 0; i < tamano; i++) {
            total += tabla[i].size();
        }
        return total;
    }

    public void mostrarEstado() {
        System.out.println("Estado del cache de sesiones:");
        for (int i = 0; i < tamano; i++) {
            if (!tabla[i].isEmpty()) {
                System.out.println("  Indice " + i + ": " + tabla[i]);
            }
        }
    }
}
