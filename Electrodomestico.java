
public class Electrodomestico {

    protected String marca;
    protected double precioBase;
    protected double coeficienteConsumo;

    public Electrodomestico(String marca, double precioBase,
                            double coeficienteConsumo) {
        this.marca = marca;
        this.precioBase = precioBase;
        this.coeficienteConsumo = coeficienteConsumo;
    }

    public double calcularGastoAnual() {
        double consumoAnual = coeficienteConsumo * 365;
        return consumoAnual * 150;
    }

    public void mostrarInformacion() {
        System.out.println("Marca: " + marca);
        System.out.println("Precio base: $" + precioBase);
        System.out.println("Coeficiente de consumo: " + coeficienteConsumo);
        System.out.println("Gasto electrico anual: $" + calcularGastoAnual());
    }
}
