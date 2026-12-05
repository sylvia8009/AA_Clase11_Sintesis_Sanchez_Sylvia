/**
 * Subclase para pagos con tarjeta de crédito o débito (comisión 3.5%).
 */
public class PagoTarjeta extends MetodoPago {
    private String ultimosCuatroDigitos;
    private String franquicia;

    public PagoTarjeta(String referencia, String titular, double montoBase, String ultimosCuatroDigitos, String franquicia) {
        // TODO 2: Invocar super(...) y validar que ultimosCuatroDigitos tenga longitud 4
        super(referencia, titular, montoBase);
        
        if (ultimosCuatroDigitos == null || !ultimosCuatroDigitos.trim().matches("\\d{4}")) {
            throw new IllegalArgumentException("Los últimos cuatro dígitos deben contener exactamente 4 números.");
        }
        if (franquicia == null || franquicia.trim().isEmpty()) {
            throw new IllegalArgumentException("La franquicia no puede estar vacía.");
        }

        this.ultimosCuatroDigitos = ultimosCuatroDigitos.trim();
        this.franquicia = franquicia.trim();
    }

    // TODO 3: Sobreescribir @Override calcularComision() -> 3.5% de montoBase (montoBase * 0.035)
    @Override
    public double calcularComision() {
        return montoBase * 0.035;
    }

    // TODO 4: Sobreescribir @Override procesarPago() mostrando franquicia y ****digitos
    @Override
    public String procesarPago() {
        return String.format("Pago con tarjeta %s (****%s) aprobado por $%.2f",
                franquicia, ultimosCuatroDigitos, calcularTotal());
    }

    // TODO 5: Sobreescribir @Override mostrarComprobante() extendiendo super.mostrarComprobante()
    @Override
    public String mostrarComprobante() {
        return String.format("%s | Canal: Tarjeta (%s ****%s)",
                super.mostrarComprobante(), franquicia, ultimosCuatroDigitos);
    }

    // TODO 6: Sobreescribir @Override toString() extendiendo super.toString()
    @Override
    public String toString() {
        return String.format("PagoTarjeta[%s, franquicia='%s', tarjeta='****%s']",
                super.toString(), franquicia, ultimosCuatroDigitos);
    }
}
