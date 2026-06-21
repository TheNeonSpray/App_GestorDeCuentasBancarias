import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;

public class Cliente {

    // Atributos
    private String nombreCompleto;
    private String cedula;
    private String sexo;
    private String correoElectronico;
    private String profesion;
    private String direccion;
    private String contrasenia;

    private ArrayList<CuentaAhorro> cuentasAhorro;
    private ArrayList<CuentaDebito> cuentasDebito;
    private ArrayList<CuentaCredito> cuentasCredito;

    // Constructor
    public Cliente(String nombreCompleto, String cedula, String sexo, String correoElectronico,
                   String profesion, String direccion, String contrasenia) {
        setNombreCompleto(nombreCompleto);
        setCedula(cedula);
        setSexo(sexo);
        setCorreoElectronico(correoElectronico);
        setProfesion(profesion);
        setDireccion(direccion);
        setContrasenia(contrasenia);

        this.cuentasAhorro = new ArrayList<>();
        this.cuentasDebito = new ArrayList<>();
        this.cuentasCredito = new ArrayList<>();
    }

    // Método privado de validación
    private boolean validarContrasenia(String contrasenia) {
        if (contrasenia == null || contrasenia.length() < 8) {
            return false;
        }

        boolean tieneMinuscula = false;
        boolean tieneMayuscula = false;
        boolean tieneNumero = false;
        boolean tieneEspecial = false;

        for (char caracter : contrasenia.toCharArray()) {
            if (Character.isLowerCase(caracter)) {
                tieneMinuscula = true;
            } else if (Character.isUpperCase(caracter)) {
                tieneMayuscula = true;
            } else if (Character.isDigit(caracter)) {
                tieneNumero = true;
            } else {
                tieneEspecial = true;
            }
        }

        return tieneMinuscula && tieneMayuscula && tieneNumero && tieneEspecial;
    }

    // Método propio de autenticación
    public boolean autenticar(String correoElectronico, String contrasenia) {
        return this.correoElectronico.equals(correoElectronico) && this.contrasenia.equals(contrasenia);
    }

    // Método privado de validación de cuentas
    private boolean existeNumeroCuenta(String numeroCuenta) {
        for (CuentaAhorro cuenta : cuentasAhorro) {
            if (cuenta.getNumeroCuenta().equals(numeroCuenta)) {
                return true;
            }
        }

        for (CuentaDebito cuenta : cuentasDebito) {
            if (cuenta.getNumeroCuenta().equals(numeroCuenta)) {
                return true;
            }
        }

        for (CuentaCredito cuenta : cuentasCredito) {
            if (cuenta.getNumeroCuenta().equals(numeroCuenta)) {
                return true;
            }
        }

        return false;
    }

    // Métodos propios para crear cuentas
    public boolean crearCuentaAhorro(String numeroCuenta, double saldoInicial, LocalDate fechaEmision,
                                     LocalDate fechaVencimiento, double porcentajeInteres) {
        if (existeNumeroCuenta(numeroCuenta)) {
            System.out.println("Ya existe una cuenta con el número " + numeroCuenta + ".");
            return false;
        }

        try {
            CuentaAhorro cuenta = new CuentaAhorro(numeroCuenta, saldoInicial, fechaEmision, fechaVencimiento, porcentajeInteres);
            cuentasAhorro.add(cuenta);
            System.out.println("Cuenta de ahorro creada correctamente.");
            return true;
        } catch (IllegalArgumentException error) {
            System.out.println("No se pudo crear la cuenta de ahorro: " + error.getMessage());
            return false;
        }
    }

    public boolean crearCuentaDebito(String numeroCuenta, double saldoInicial, LocalDate fechaEmision,
                                     LocalDate fechaVencimiento, double porcentajeInteres) {
        if (existeNumeroCuenta(numeroCuenta)) {
            System.out.println("Ya existe una cuenta con el número " + numeroCuenta + ".");
            return false;
        }

        try {
            CuentaDebito cuenta = new CuentaDebito(numeroCuenta, saldoInicial, fechaEmision, fechaVencimiento, porcentajeInteres);
            cuentasDebito.add(cuenta);
            System.out.println("Cuenta de débito creada correctamente.");
            return true;
        } catch (IllegalArgumentException error) {
            System.out.println("No se pudo crear la cuenta de débito: " + error.getMessage());
            return false;
        }
    }

    public boolean crearCuentaCredito(String numeroCuenta, double limiteCredito, String tipo,
                                      LocalDate fechaEmision, LocalDate fechaVencimiento,
                                      double porcentajeInteres) {
        if (existeNumeroCuenta(numeroCuenta)) {
            System.out.println("Ya existe una cuenta con el número " + numeroCuenta + ".");
            return false;
        }

        try {
            CuentaCredito cuenta = new CuentaCredito(numeroCuenta, limiteCredito, tipo, fechaEmision, fechaVencimiento, porcentajeInteres);
            cuentasCredito.add(cuenta);
            System.out.println("Cuenta de crédito creada correctamente.");
            return true;
        } catch (IllegalArgumentException error) {
            System.out.println("No se pudo crear la cuenta de crédito: " + error.getMessage());
            return false;
        }
    }

    // Método propio de cálculo
    public double calcularSaldoConsolidado() {
        double total = 0;

        for (CuentaAhorro cuenta : cuentasAhorro) {
            total += cuenta.getSaldo();
        }

        for (CuentaDebito cuenta : cuentasDebito) {
            total += cuenta.getSaldo();
        }

        for (CuentaCredito cuenta : cuentasCredito) {
            total -= cuenta.getSaldo();
        }

        return total;
    }

    // Método propio para mostrar información en consola
    public void mostrarReporteCuentas() {
        System.out.println("=== REPORTE DE CUENTAS DEL CLIENTE ===");
        System.out.println("Cliente: " + nombreCompleto);
        System.out.println("Cédula: " + cedula);

        System.out.println("\n--- Cuentas de ahorro ---");
        if (cuentasAhorro.isEmpty()) {
            System.out.println("No tiene cuentas de ahorro.");
        } else {
            for (CuentaAhorro cuenta : cuentasAhorro) {
                System.out.println(cuenta);
            }
        }

        System.out.println("\n--- Cuentas de débito ---");
        if (cuentasDebito.isEmpty()) {
            System.out.println("No tiene cuentas de débito.");
        } else {
            for (CuentaDebito cuenta : cuentasDebito) {
                System.out.println(cuenta);
            }
        }

        System.out.println("\n--- Cuentas de crédito ---");
        if (cuentasCredito.isEmpty()) {
            System.out.println("No tiene cuentas de crédito.");
        } else {
            for (CuentaCredito cuenta : cuentasCredito) {
                System.out.println(cuenta);
            }
        }

        System.out.printf("%nSaldo consolidado: $%.2f%n", calcularSaldoConsolidado());
    }

    // Getters
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getCedula() {
        return cedula;
    }

    public String getSexo() {
        return sexo;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public String getProfesion() {
        return profesion;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public ArrayList<CuentaAhorro> getCuentasAhorro() {
        return new ArrayList<>(cuentasAhorro);
    }

    public ArrayList<CuentaDebito> getCuentasDebito() {
        return new ArrayList<>(cuentasDebito);
    }

    public ArrayList<CuentaCredito> getCuentasCredito() {
        return new ArrayList<>(cuentasCredito);
    }

    // Setters
    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.isBlank()) {
            throw new IllegalArgumentException("El nombre completo no puede estar vacío.");
        }

        this.nombreCompleto = nombreCompleto;
    }

    public void setCedula(String cedula) {
        if (cedula == null || cedula.isBlank()) {
            throw new IllegalArgumentException("La cédula no puede estar vacía.");
        }

        this.cedula = cedula;
    }

    public void setSexo(String sexo) {
        if (sexo == null || sexo.isBlank()) {
            throw new IllegalArgumentException("El sexo no puede estar vacío.");
        }

        this.sexo = sexo;
    }

    public void setCorreoElectronico(String correoElectronico) {
        if (correoElectronico == null || correoElectronico.isBlank()) {
            throw new IllegalArgumentException("El correo electrónico no puede estar vacío.");
        }

        this.correoElectronico = correoElectronico;
    }

    public void setProfesion(String profesion) {
        if (profesion == null || profesion.isBlank()) {
            throw new IllegalArgumentException("La profesión no puede estar vacía.");
        }

        this.profesion = profesion;
    }

    public void setDireccion(String direccion) {
        if (direccion == null || direccion.isBlank()) {
            throw new IllegalArgumentException("La dirección no puede estar vacía.");
        }

        this.direccion = direccion;
    }

    public void setContrasenia(String contrasenia) {
        if (!validarContrasenia(contrasenia)) {
            throw new IllegalArgumentException(
                    "La contraseña debe tener mínimo 8 caracteres, una mayúscula, una minúscula, un número y un carácter especial."
            );
        }

        this.contrasenia = contrasenia;
    }

    public void setCuentasAhorro(ArrayList<CuentaAhorro> cuentasAhorro) {
        if (cuentasAhorro == null) {
            throw new IllegalArgumentException("La lista de cuentas de ahorro no puede ser nula.");
        }

        this.cuentasAhorro = cuentasAhorro;
    }

    public void setCuentasDebito(ArrayList<CuentaDebito> cuentasDebito) {
        if (cuentasDebito == null) {
            throw new IllegalArgumentException("La lista de cuentas de débito no puede ser nula.");
        }

        this.cuentasDebito = cuentasDebito;
    }

    public void setCuentasCredito(ArrayList<CuentaCredito> cuentasCredito) {
        if (cuentasCredito == null) {
            throw new IllegalArgumentException("La lista de cuentas de crédito no puede ser nula.");
        }

        this.cuentasCredito = cuentasCredito;
    }

    // Método estándar toString
    @Override
    public String toString() {
        return "Cliente\n" +
                "Nombre completo: " + nombreCompleto + "\n" +
                "Cédula: " + cedula + "\n" +
                "Sexo: " + sexo + "\n" +
                "Correo electrónico: " + correoElectronico + "\n" +
                "Profesión: " + profesion + "\n" +
                "Dirección: " + direccion + "\n" +
                "Cuentas de ahorro: " + cuentasAhorro.size() + "\n" +
                "Cuentas de débito: " + cuentasDebito.size() + "\n" +
                "Cuentas de crédito: " + cuentasCredito.size();
    }

    // Método estándar equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Cliente)) {
            return false;
        }

        Cliente otroCliente = (Cliente) obj;
        return Objects.equals(this.cedula, otroCliente.cedula);
    }

    // Método estándar hashCode
    @Override
    public int hashCode() {
        return Objects.hash(cedula);
    }
}