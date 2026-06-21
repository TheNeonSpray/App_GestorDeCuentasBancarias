import java.time.LocalDate;
import java.util.Objects;

public class CuentaCredito {

    // Atributos
    private String numeroCuenta;
    private double saldo;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private double porcentajeInteres;
    private double limiteCredito;
    private String tipo;

    // Constructor
    public CuentaCredito(String numeroCuenta, double limiteCredito, String tipo,
                         LocalDate fechaEmision, LocalDate fechaVencimiento,
                         double porcentajeInteres) {
        this.saldo = 0.0;

        setNumeroCuenta(numeroCuenta);
        setLimiteCredito(limiteCredito);
        setTipo(tipo);
        setFechaEmision(fechaEmision);
        setFechaVencimiento(fechaVencimiento);
        setPorcentajeInteres(porcentajeInteres);
    }

    // Método propio de validación
    public boolean estaVencida() {
        return !fechaVencimiento.isAfter(LocalDate.now());
    }

    // Método propio para realizar pagos con crédito
    public boolean pagar(double monto) {
        if (estaVencida()) {
            System.out.println("Transacción bloqueada: la cuenta de crédito está vencida.");
            return false;
        }

        if (monto <= 0) {
            System.out.println("El monto del pago debe ser mayor a cero.");
            return false;
        }

        if (saldo + monto > limiteCredito) {
            System.out.println("Pago rechazado: la deuda no puede superar el límite de crédito.");
            return false;
        }

        saldo += monto;
        System.out.println("Pago realizado con crédito. La deuda aumentó correctamente.");
        return true;
    }

    // Método propio para abonar a la deuda
    public boolean abonar(double monto) {
        if (estaVencida()) {
            System.out.println("Transacción bloqueada: la cuenta de crédito está vencida.");
            return false;
        }

        if (monto <= 0) {
            System.out.println("El monto del abono debe ser mayor a cero.");
            return false;
        }

        if (saldo - monto < 0) {
            System.out.println("Abono rechazado: no puede abonar más que la deuda actual.");
            return false;
        }

        saldo -= monto;
        System.out.println("Abono realizado correctamente. La deuda disminuyó.");
        return true;
    }

    // Método propio para generar intereses
    public boolean generarIntereses() {
        if (estaVencida()) {
            System.out.println("No se pueden generar intereses: la cuenta de crédito está vencida.");
            return false;
        }

        if (saldo == 0) {
            System.out.println("No se generaron intereses porque no hay deuda.");
            return true;
        }

        double intereses = saldo * porcentajeInteres;

        if (saldo + intereses > limiteCredito) {
            System.out.println("No se pueden generar intereses porque la deuda superaría el límite de crédito.");
            return false;
        }

        saldo += intereses;
        System.out.printf("Intereses generados: $%.2f. Deuda actual: $%.2f%n", intereses, saldo);
        return true;
    }

    // Getters
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public double getPorcentajeInteres() {
        return porcentajeInteres;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public String getTipo() {
        return tipo;
    }

    // Setters
    public void setNumeroCuenta(String numeroCuenta) {
        if (numeroCuenta == null || numeroCuenta.isBlank()) {
            throw new IllegalArgumentException("El número de cuenta no puede estar vacío.");
        }

        this.numeroCuenta = numeroCuenta;
    }

    public void setSaldo(double saldo) {
        if (saldo < 0) {
            throw new IllegalArgumentException("La deuda no puede ser negativa.");
        }

        if (saldo > limiteCredito) {
            throw new IllegalArgumentException("La deuda no puede superar el límite de crédito.");
        }

        this.saldo = saldo;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        if (fechaEmision == null) {
            throw new IllegalArgumentException("La fecha de emisión no puede ser nula.");
        }

        this.fechaEmision = fechaEmision;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        if (fechaVencimiento == null) {
            throw new IllegalArgumentException("La fecha de vencimiento no puede ser nula.");
        }

        this.fechaVencimiento = fechaVencimiento;
    }

    public void setPorcentajeInteres(double porcentajeInteres) {
        if (porcentajeInteres < 0) {
            throw new IllegalArgumentException("El porcentaje de interés no puede ser negativo.");
        }

        this.porcentajeInteres = porcentajeInteres;
    }

    public void setLimiteCredito(double limiteCredito) {
        if (limiteCredito <= 0) {
            throw new IllegalArgumentException("El límite de crédito debe ser mayor a cero.");
        }

        if (saldo > limiteCredito) {
            throw new IllegalArgumentException("El límite de crédito no puede ser menor que la deuda actual.");
        }

        this.limiteCredito = limiteCredito;
    }

    public void setTipo(String tipo) {
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("El tipo de cuenta de crédito no puede estar vacío.");
        }

        this.tipo = tipo;
    }

    // Método estándar toString
    @Override
    public String toString() {
        return "Cuenta de Crédito\n" +
                "Número de cuenta: " + numeroCuenta + "\n" +
                "Deuda actual: $" + saldo + "\n" +
                "Límite de crédito: $" + limiteCredito + "\n" +
                "Tipo: " + tipo + "\n" +
                "Fecha de emisión: " + fechaEmision + "\n" +
                "Fecha de vencimiento: " + fechaVencimiento + "\n" +
                "Porcentaje de interés: " + porcentajeInteres;
    }

    // Método estándar equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof CuentaCredito)) {
            return false;
        }

        CuentaCredito otraCuenta = (CuentaCredito) obj;
        return Objects.equals(this.numeroCuenta, otraCuenta.numeroCuenta);
    }

    // Método estándar hashCode
    @Override
    public int hashCode() {
        return Objects.hash(numeroCuenta);
    }
}