import java.time.LocalDate;

public class Main {

    // Método principal
    public static void main(String[] args) {

        // Mensaje inicial del programa
        System.out.println("=== SISTEMA BANCARIO - PRUEBA ===\n");

        // Creación del sistema bancario
        SistemaBancario sistema = new SistemaBancario();

        // Creación del administrador
        Administrador administrador = new Administrador(
                "Han Solo",
                "1-1111-1111",
                "adminSolo@banco.com",
                "AdminHalcon1977!"
        );

        // Registro del administrador en el sistema
        sistema.registrarAdministrador(administrador);

        // Creación del cliente
        Cliente cliente = new Cliente(
                "Luke Skywalker",
                "2-2222-2222",
                "M",
                "Lucky@gmail.com",
                "Granjero",
                "Tatooine",
                "G00dJ3d!"
        );

        // Registro del cliente en el sistema
        sistema.registrarCliente(cliente);

        // Creación de fechas para las cuentas
        LocalDate fechaEmision = LocalDate.now();
        LocalDate fechaVencimiento = fechaEmision.plusYears(3);

        // Creación de cuenta de ahorro para el cliente
        cliente.crearCuentaAhorro(
                "AH-001",
                500.00,
                fechaEmision,
                fechaVencimiento,
                0.05
        );

        // Creación de cuenta de débito para el cliente
        cliente.crearCuentaDebito(
                "DE-001",
                250.00,
                fechaEmision,
                fechaVencimiento,
                0.02
        );

        // Creación de cuenta de crédito para el cliente
        cliente.crearCuentaCredito(
                "CR-001",
                1000.00,
                "Cashback",
                fechaEmision,
                fechaVencimiento,
                0.08
        );

        // Obtención de las cuentas creadas para realizar pruebas
        CuentaAhorro cuentaAhorro = cliente.getCuentasAhorro().get(0);
        CuentaDebito cuentaDebito = cliente.getCuentasDebito().get(0);
        CuentaCredito cuentaCredito = cliente.getCuentasCredito().get(0);

        // Pruebas de autenticación
        System.out.println("\n=== PRUEBAS DE AUTENTICACIÓN ===");
        System.out.println("Admin autenticado: " + administrador.autenticar("adminSolo@banco.com", "AdminHalcon1977!"));
        System.out.println("Cliente autenticado: " + cliente.autenticar("Lucky@gmail.com", "G00dJ3d!"));
        System.out.println("Cliente con contraseña incorrecta: " + cliente.autenticar("Lucky@gmail.com", "incorrecta"));

        // Pruebas de cuenta de ahorro
        System.out.println("\n=== PRUEBAS CUENTA AHORRO ===");
        cuentaAhorro.depositar(100);
        cuentaAhorro.pagar(50);
        cuentaAhorro.pagar(600);
        cuentaAhorro.generarIntereses();

        // Pruebas de cuenta de débito
        System.out.println("\n=== PRUEBAS CUENTA DÉBITO ===");
        cuentaDebito.depositar(75);
        cuentaDebito.pagar(100);
        cuentaDebito.pagar(500);
        cuentaDebito.generarIntereses();

        // Pruebas de cuenta de crédito
        System.out.println("\n=== PRUEBAS CUENTA CRÉDITO ===");
        cuentaCredito.pagar(300);
        cuentaCredito.pagar(800);
        cuentaCredito.abonar(100);
        cuentaCredito.generarIntereses();

        // Impresión de la lista de clientes registrados
        System.out.println("\n=== LISTA DE CLIENTES ===");
        sistema.mostrarClientes();

        // Impresión del reporte de cuentas del cliente
        System.out.println("\n=== REPORTE DEL CLIENTE ===");
        cliente.mostrarReporteCuentas();

        // Impresión del reporte general de cuentas del sistema
        System.out.println("\n=== REPORTE GENERAL DEL SISTEMA ===");
        sistema.mostrarTodasLasCuentas();

        // Mensaje final del programa
        System.out.println("\n=== FIN DE LA PRUEBA ===");
    }
}