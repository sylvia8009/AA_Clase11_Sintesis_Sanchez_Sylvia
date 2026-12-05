import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal para probar el polimorfismo con una colección de MetodoPago.
 * PASO FINAL: Instanciar las subclases dentro de List<MetodoPago> y recorrerlas
 * sin usar condicionales if/else por tipo de objeto.
 */
public class Main {
    public static void main(String[] args) {
        List<MetodoPago> lotePagos = new ArrayList<>();

        // TODO 1: Agregar al menos un objeto de cada subclase a lotePagos:
        // PagoEfectivo, PagoTarjeta, PagoTransferencia y PagoBilleteraDigital
        lotePagos.add(new PagoEfectivo("PAG-001", "Sylvia Sánchez", 45.00, 50.00));
        lotePagos.add(new PagoTarjeta("PAG-002", "Carlos Mendoza", 120.00, "4821", "Visa"));
        lotePagos.add(new PagoTransferencia("PAG-003", "María Fernanda Torres", 85.50, "Banco Pichincha", "TRF-90412"));
        lotePagos.add(new PagoBilleteraDigital("PAG-004", "Andrés Viteri", 250.00, "Deuna!", "@aviteri99"));

        // TODO 2: Recorrer lotePagos con un ciclo for-each de tipo MetodoPago
        // Imprimir pago.procesarPago(), pago.mostrarComprobante() y pago (toString)
        // Acumular totalComisiones y totalRecaudado polimórficamente
        double totalComisiones = 0.0;
        double totalRecaudado = 0.0;

        System.out.println("=========================================================================");
        System.out.println("             SISTEMA DE PROCESAMIENTO DE PAGOS POLIMÓRFICOS              ");
        System.out.println("=========================================================================\n");

        for (MetodoPago pago : lotePagos) {
            System.out.println("-> Proceso:     " + pago.procesarPago());
            System.out.println("-> Comprobante: " + pago.mostrarComprobante());
            System.out.println("-> Resumen:     " + pago); // Invoca implícitamente pago.toString()
            System.out.println("-------------------------------------------------------------------------");

            totalComisiones += pago.calcularComision();
            totalRecaudado += pago.calcularTotal();
        }

        System.out.println("\n=========================== RESUMEN DEL LOTE ============================");
        System.out.printf("Total de transacciones procesadas: %d%n", lotePagos.size());
        System.out.printf("Total comisiones recaudadas:       $%.2f%n", totalComisiones);
        System.out.printf("Total general recaudado:           $%.2f%n", totalRecaudado);
        System.out.println("=========================================================================");
    }
}
