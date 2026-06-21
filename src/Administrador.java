import java.util.Objects;

public class Administrador {

    // Atributos
    private String nombreCompleto;
    private String cedula;
    private String correoElectronico;
    private String contrasenia;

    // Constructor
    public Administrador(String nombreCompleto, String cedula, String correoElectronico, String contrasenia) {
        setNombreCompleto(nombreCompleto);
        setCedula(cedula);
        setCorreoElectronico(correoElectronico);
        setContrasenia(contrasenia);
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

    // Método propio de la clase
    public boolean autenticar(String correoElectronico, String contrasenia) {
        return this.correoElectronico.equals(correoElectronico) && this.contrasenia.equals(contrasenia);
    }

    // Getters
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getCedula() {
        return cedula;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public String getContrasenia() {
        return contrasenia;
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

    public void setCorreoElectronico(String correoElectronico) {
        if (correoElectronico == null || correoElectronico.isBlank()) {
            throw new IllegalArgumentException("El correo electrónico no puede estar vacío.");
        }

        this.correoElectronico = correoElectronico;
    }

    public void setContrasenia(String contrasenia) {
        if (!validarContrasenia(contrasenia)) {
            throw new IllegalArgumentException(
                    "La contraseña debe tener mínimo 8 caracteres, una mayúscula, una minúscula, un número y un carácter especial."
            );
        }

        this.contrasenia = contrasenia;
    }

    // Método estándar toString
    @Override
    public String toString() {
        return "Administrador\n" +
                "Nombre completo: " + nombreCompleto + "\n" +
                "Cédula: " + cedula + "\n" +
                "Correo electrónico: " + correoElectronico;
    }

    // Método estándar equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Administrador)) {
            return false;
        }

        Administrador otroAdministrador = (Administrador) obj;
        return Objects.equals(this.cedula, otroAdministrador.cedula);
    }

    // Método estándar hashCode
    @Override
    public int hashCode() {
        return Objects.hash(cedula);
    }
}