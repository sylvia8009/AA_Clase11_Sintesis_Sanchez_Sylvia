/**
 * Subclase para pagos por billetera digital (1.5% con tope máximo de $3.00).
 */
public class PagoBilleteraDigital extends MetodoPago {
    private String proveedor;
    private String aliasUsuario;

    public PagoBilleteraDigital(String referencia, String titular, double montoBase, String proveedor, String aliasUsuario) {
        // TODO 2: Invocar super(...) y validar proveedor y aliasUsuario
        super(referencia, titular, montoBase);

        if (proveedor == null || proveedor.trim().isEmpty()) {
            throw new IllegalArgumentException("El proveedor de la billetera digital no puede estar vacío.");
        }
        if (aliasUsuario == null || aliasUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("El alias del usuario no puede estar vacío.");
        }

        this.proveedor = proveedor.trim();
        this.aliasUsuario = aliasUsuario.trim();
    }

    // TODO 3: Sobreescribir @Override calcularComision() -> Math.min(montoBase * 0.015, 3.00)
    @Override
    public double calcularComision() {
        return Math.min(montoBase * 0.015, 3.00);
    }

    // TODO 4: Sobreescribir @Override procesarPago() indicando débito QR del proveedor y alias
    @Override
    public String procesarPago() {
        return String.format("Débito QR desde billetera %s (usuario: %s) aprobado por $%.2f",
                proveedor, aliasUsuario, calcularTotal());
    }

    // TODO 5: Sobreescribir @Override mostrarComprobante() extendiendo super.mostrarComprobante()
    @Override
    public String mostrarComprobante() {
        return String.format("%s | Canal: Billetera Digital (%s - %s)",
                super.mostrarComprobante(), proveedor, aliasUsuario);
    }

    // TODO 6: Sobreescribir @Override toString() extendiendo super.toString()
    @Override
    public String toString() {
        return String.format("PagoBilleteraDigital[%s, proveedor='%s', alias='%s']",
                super.toString(), proveedor, aliasUsuario);
    }
}
