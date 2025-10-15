public class Hello extends Personajes {
    private int barreraAmor;
    private int electricidad;

    public Hello(int fuerza, int telequinesis, int barreraAmor, int electricidad) {
        super(fuerza, telequinesis);
        this.barreraAmor = barreraAmor;
        this.electricidad = electricidad;
    }

    public int getBarreraAmor() {
        return barreraAmor;
    }

    public void setBarreraAmor(int barreraAmor) {
        this.barreraAmor = barreraAmor;
    }

    public int getElectricidad() {
        return electricidad;
    }

    public void setElectricidad(int electricidad) {
        this.electricidad = electricidad;
    }

    @Override
    public void volar() {
        System.out.println("Hello Kitty esta volando");
    }
}
