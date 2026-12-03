
public class Main {

    public static void main(String[] args) {

        Lavarropa lavarropa = new Lavarropa(
                "Samsung", 650000,
                1.5, 9, 12, "A"
        );

        Heladera heladera = new Heladera(
                "Whirlpool", 950000,
                2.0, 100, true, "B"
        );

        lavarropa.mostrarInformacion();
        heladera.mostrarInformacion();

        System.out.println("\n===== RESUMEN DE GASTOS =====");

        System.out.println("Gasto anual del lavarropas: $"
                + lavarropa.calcularGastoAnual());

        System.out.println("Gasto anual de la heladera: $"
                + heladera.calcularGastoAnual());

        double gastoTotal = lavarropa.calcularGastoAnual()
                + heladera.calcularGastoAnual();

        System.out.println("Gasto anual total: $" + gastoTotal);
    }
}
