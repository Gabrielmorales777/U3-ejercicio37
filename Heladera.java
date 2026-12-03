
public class Heladera extends Electrodomestico {

    private double capacidadFreezer;
    private boolean tecnologiaNoFrost;
    private String categoriaEnergetica;

    public Heladera(String marca, double precioBase,
                    double coeficienteConsumo, double capacidadFreezer,
                    boolean tecnologiaNoFrost, String categoriaEnergetica) {

        super(marca, precioBase, coeficienteConsumo);
        this.capacidadFreezer = capacidadFreezer;
        this.tecnologiaNoFrost = tecnologiaNoFrost;
        this.categoriaEnergetica = categoriaEnergetica;
    }

    @Override
    public double calcularGastoAnual() {

        double gastoBase = super.calcularGastoAnual();

        if (categoriaEnergetica.equalsIgnoreCase("A")) {
            gastoBase *= 0.80;
        } else if (categoriaEnergetica.equalsIgnoreCase("B")) {
            gastoBase *= 0.90;
        }

        if (tecnologiaNoFrost) {
            gastoBase += 5000;
        }

        return gastoBase;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- HELADERA ---");
        super.mostrarInformacion();
        System.out.println("Capacidad del freezer: " + capacidadFreezer + " litros");
        System.out.println("Tecnologia No Frost: " + tecnologiaNoFrost);
        System.out.println("Categoria energetica: " + categoriaEnergetica);
    }
}
