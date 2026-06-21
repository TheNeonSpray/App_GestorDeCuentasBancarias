import java.time.LocalDate;
import java.util.Objects;

public class CuentaAhorro {

    // Constante
    private static final double SALDO_MINIMO = 100.0;

    // Atributos
    private String numeroCuenta;
    private double saldo;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private double porcentajeInteres;

    // Constructor
    public CuentaAhorro(String numeroCuenta, double saldo, LocalDate fechaEmision,
                        LocalDate fechaVencimiento, double porcentajeInteres) {
        setNumeroCuenta(numeroCuenta);
        setSaldo(saldo);
        setFechaEmision(fechaEmision);
        setFechaVencimiento(fechaVencimiento);
        setPorcentajeInteres(porcentajeInteres);
    }

    // Método propio de validación
    public boolean estaVencida() {
        return !fechaVencimiento.isAfter(LocalDate.now());
    }

    // Método propio para depositar dinero
    public boolean depositar(double monto) {
        if (estaVencida()) {
            System.out.println("Transacción bloqueada: la cuenta de ahorro está vencida.");
            return false;
        }

        if (monto <= 0) {
            System.out.println("El monto del depósito debe ser mayor a cero.");
            return false;
        }

        saldo += monto;
        System.out.println("Depósito realizado correctamente.");
        return true;
    }

    // Método propio para realizar pagos
    public boolean pagar(double monto) {
        if (estaVencida()) {
            System.out.println("Transacción bloqueada: la cuenta de ahorro está vencida.");
            return false;
        }

        if (monto <= 0) {
            System.out.println("El monto del pago debe ser mayor a cero.");
            return false;
        }

        if (saldo - monto < SALDO_MINIMO) {
            System.out.println("Pago rechazado: la cuenta de ahorro debe mantener al menos $" + SALDO_MINIMO + ".");
            return false;
        }

        saldo -= monto;
        System.out.println("Pago realizado correctamente.");
        return true;
    }

    // Método propio para generar intereses
    public boolean generarIntereses() {
        if (estaVencida()) {
            System.out.println("No se pueden generar intereses: la cuenta de ahorro está vencida.");
            return false;
        }

        double intereses = saldo * porcentajeInteres;
        saldo += intereses;

        System.out.printf("Intereses generados: $%.2f. Nuevo saldo: $%.2f%n", intereses, saldo);
        return true;
    }

    // Getter estático de la constante
    public static double getSaldoMinimo() {
        return SALDO_MINIMO;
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

    // Setters
    public void setNumeroCuenta(String numeroCuenta) {
        if (numeroCuenta == null || numeroCuenta.isBlank()) {
            throw new IllegalArgumentException("El número de cuenta no puede estar vacío.");
        }

        this.numeroCuenta = numeroCuenta;
    }

    public void setSaldo(double saldo) {
        if (saldo < SALDO_MINIMO) {
            throw new IllegalArgumentException("La cuenta de ahorro debe mantener al menos $" + SALDO_MINIMO + ".");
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

    // Método estándar toString
    @Override
    public String toString() {
        return "Cuenta de Ahorro\n" +
                "Número de cuenta: " + numeroCuenta + "\n" +
                "Saldo: $" + saldo + "\n" +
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

        if (!(obj instanceof CuentaAhorro)) {
            return false;
        }

        CuentaAhorro otraCuenta = (CuentaAhorro) obj;
        return Objects.equals(this.numeroCuenta, otraCuenta.numeroCuenta);
    }

    // Método estándar hashCode
    @Override
    public int hashCode() {
        return Objects.hash(numeroCuenta);
    }
}