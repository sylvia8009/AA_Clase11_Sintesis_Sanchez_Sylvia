/**
 * Subclase para pagos en efectivo.
 * PASO 2: Aplicar herencia (extends MetodoPago) y sobreescribir métodos con @Override.
 */
public class PagoEfectivo extends MetodoPago {
    private double montoEntregado;

    public PagoEfectivo(String referencia, String titular, double montoBase, double montoEntregado) {
        // TODO 2: Invocar super(referencia, titular, montoBase)
        super(referencia, titular, montoBase);
        
        // TODO 3: Validar que montoEntregado >= montoBase y asignarlo
        if (montoEntregado < montoBase) {
            throw new IllegalArgumentException("El monto entregado debe ser mayor o igual al monto base.");
        }
        this.montoEntregado = montoEntregado;
    }

    public double calcularVuelto() {
        // TODO 4: Retornar montoEntregado - calcularTotal()
        return montoEntregado - calcularTotal();
    }

    // TODO 5: Sobreescribir @Override calcularComision() retornando 0.0
    @Override
    public double calcularComision() {
        return 0.0;
    }

    // TODO 6: Sobreescribir @Override procesarPago() indicando confirmación y vuelto
    @Override
    public String procesarPago() {
        return String.format("Pago en efectivo confirmado. Entregado: $%.2f | Vuelto: $%.2f",
                montoEntregado, calcularVuelto());
    }

    // TODO 7: Sobreescribir @Override mostrarComprobante() reutilizando super.mostrarComprobante()
    @Override
    public String mostrarComprobante() {
        return String.format("%s | Canal: Efectivo | Entregado: $%.2f | Vuelto: $%.2f",
                super.mostrarComprobante(), montoEntregado, calcularVuelto());
    }

    // TODO 8: Sobreescribir @Override toString() reutilizando super.toString()
    @Override
    public String toString() {
        return String.format("PagoEfectivo[%s, entregado=$%.2f, vuelto=$%.2f]",
                super.toString(), montoEntregado, calcularVuelto());
    }
}

