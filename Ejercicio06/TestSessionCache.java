public class TestSessionCache {

    public static void main(String[] args) throws InterruptedException {
        SessionCache cache = new SessionCache(7);

        System.out.println("=== PASO 1: Tres usuarios inician sesion ===");
        // Usuario 1: token valido por 10 segundos
        cache.login("abc123", "ana", "admin", 10_000);
        // Usuario 2: token valido por 8 segundos
        cache.login("xyz789", "luis", "user", 8_000);
        // Usuario 3: token que YA expiro (ttl negativo simula que expiro hace 5 segundos)
        cache.login("def456", "rosa", "user", -5_000);

        cache.mostrarEstado();

        System.out.println("\n=== PASO 2: Se validan los tokens (uno ya expiro) ===");
        cache.validate("abc123"); // deberia ser valido
        cache.validate("xyz789"); // deberia ser valido
        cache.validate("def456"); // deberia estar expirado -> null

        System.out.println("\n=== PASO 3: Un usuario cierra sesion explicitamente ===");
        cache.logout("xyz789");
        cache.mostrarEstado();

        System.out.println("\n=== PASO 4: Se llama cleanExpired() ===");
        cache.cleanExpired();
        cache.mostrarEstado();

        int activas = cache.contarSesionesActivas();
        System.out.println("\n=== RESULTADO FINAL ===");
        System.out.println("Sesiones activas restantes: " + activas);
    }
}
