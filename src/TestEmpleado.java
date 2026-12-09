public class TestEmpleado {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Marta Sánchez", 3200.0, "Dirección IT", 800.0);
        Desarrollador dev = new Desarrollador("David Torres", 2400.0, "Desarrollo Backend", "Java");

        System.out.println("--- GERENTE ---");
        gerente.mostrarInformacion();

        System.out.println("\n--- DESARROLLADOR ---");
        dev.mostrarInformacion();

    }
}
