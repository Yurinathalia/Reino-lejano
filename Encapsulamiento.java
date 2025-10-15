public class Encapsulamiento { 
    private String nombre;
    private int inteligencia;

    public Encapsulamiento(String nombre, int inteligencia) {
        this.nombre = nombre;
        this.inteligencia = inteligencia;
    }

    public String getNombre() {
        return nombre;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setInteligencia(int inteligencia) { 
        this.inteligencia = inteligencia;
    }
}