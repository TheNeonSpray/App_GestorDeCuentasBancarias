import java.util.ArrayList;
import java.util.Objects;

public class SistemaBancario {

    // Atributos
    private Administrador administrador;
    private ArrayList<Cliente> clientes;

    // Constructor
    public SistemaBancario() {
        this.administrador = null;
        this.clientes = new ArrayList<>();
    }

    // Métodos propios de la clase
    public boolean hayAdministradorRegistrado() {
        return administrador != null;
    }

    public boolean registrarAdministrador(Administrador administrador) {
        if (administrador == null) {
            System.out.println("No se puede registrar un administrador nulo.");
            return false;
        }

        if (hayAdministradorRegistrado()) {
            System.out.println("Ya existe un administrador registrado en el sistema.");
            return false;
        }

        this.administrador = administrador;
        System.out.println("Administrador registrado correctamente.");
        return true;
    }

    public boolean registrarCliente(Cliente cliente) {
        if (!hayAdministradorRegistrado()) {
            System.out.println("No se pueden registrar clientes hasta registrar un administrador.");
            return false;
        }

        if (cliente == null) {
            System.out.println("No se puede registrar un cliente nulo.");
            return false;
        }

        for (Cliente c : clientes) {
            if (c.getCedula().equals(cliente.getCedula())) {
                System.out.println("Ya existe un cliente registrado con esa cédula.");
                return false;
            }
        }

        clientes.add(cliente);
        System.out.println("Cliente registrado correctamente.");
        return true;
    }

    public Cliente buscarClientePorCorreo(String correoElectronico) {
        for (Cliente cliente : clientes) {
            if (cliente.getCorreoElectronico().equals(correoElectronico)) {
                return cliente;
            }
        }

        return null;
    }

    public void mostrarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        System.out.println("=== CLIENTES REGISTRADOS ===");

        for (Cliente cliente : clientes) {
            System.out.println(cliente);
            System.out.println("----------------------------");
        }
    }

    public void mostrarTodasLasCuentas() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados, por lo tanto no hay cuentas.");
            return;
        }

        System.out.println("=== REPORTE GENERAL DE CUENTAS ===");

        for (Cliente cliente : clientes) {
            cliente.mostrarReporteCuentas();
            System.out.println("===================================");
        }
    }

    // Getters
    public Administrador getAdministrador() {
        return administrador;
    }

    public ArrayList<Cliente> getClientes() {
        return new ArrayList<>(clientes);
    }

    // Setters
    public void setAdministrador(Administrador administrador) {
        this.administrador = administrador;
    }

    public void setClientes(ArrayList<Cliente> clientes) {
        this.clientes = clientes;
    }

    // Método estándar toString
    @Override
    public String toString() {
        return "Sistema Bancario\n" +
                "Administrador registrado: " + (administrador != null ? administrador.getNombreCompleto() : "No registrado") + "\n" +
                "Cantidad de clientes: " + clientes.size();
    }

    // Método estándar equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof SistemaBancario)) {
            return false;
        }

        SistemaBancario otroSistema = (SistemaBancario) obj;

        return Objects.equals(this.administrador, otroSistema.administrador) &&
                Objects.equals(this.clientes, otroSistema.clientes);
    }

    // Método estándar hashCode
    @Override
    public int hashCode() {
        return Objects.hash(administrador, clientes);
    }
}