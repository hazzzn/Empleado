public class Gerente extends Empleado {
    private double bono;

    public Gerente(String nombre, double salario, String departamento, double bono) {
        super(nombre, salario, departamento);
        this.bono = bono;
    }

    public double getBono() {
        return bono;
    }

    public double calcularSalarioTotal() {
        // Como 'salario' es private en Empleado, debemos leerlo con getSalario()
        return getSalario() + bono;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Bono: " + bono + " € | Salario total: " + calcularSalarioTotal() + " €");
    }
}
