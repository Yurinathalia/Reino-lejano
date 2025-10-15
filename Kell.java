public class Kell extends Personajes {
    private int velocidad;
    private int visionLacer;

    public Kell(int fuerza, int telequinesis, int velocidad, int visionLacer) {
        super(fuerza, telequinesis);
        this.velocidad = velocidad;
        this.visionLacer = visionLacer;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public int getVisionLacer() {
        return visionLacer;
    }

    public void setVisionLacer(int visionLacer) {
        this.visionLacer = visionLacer;
    }

    @Override
    public void volar() {
        System.out.println("Kell-ell esta volando");
    }
}