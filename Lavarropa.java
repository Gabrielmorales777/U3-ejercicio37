
public class Lavarropa extends Electrodomestico {

    private double capacidadKg;
    private int programasLavado;
    private String categoriaEnergetica;

    public Lavarropa(String marca, double precioBase,
                     double coeficienteConsumo, double capacidadKg,
                     int programasLavado, String categoriaEnergetica) {

        super(marca, precioBase, coeficienteConsumo);
        this.capacidadKg = capacidadKg;
        this.programasLavado = programasLavado;
        this.categoriaEnergetica = categoriaEnergetica;
    }

    @Override
    public double calcularGastoAnual() {

        double gastoBase = super.calcularGastoAnual();

        if (categoriaEnergetica.equalsIgnoreCase("A")) {
            return gastoBase * 0.80;
        } else if (categoriaEnergetica.equalsIgnoreCase("B")) {
            return gastoBase * 0.90;
        } else {
            return gastoBase;
        }
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- LAVARROPAS ---");
        super.mostrarInformacion();
        System.out.println("Capacidad: " + capacidadKg + " kg");
        System.out.println("Programas de lavado: " + programasLavado);
        System.out.println("Categoria energetica: " + categoriaEnergetica);
    }
}
