public class Hombre extends Personajes {
    private String telaraña;
    private int vestirAutomatico;

    public Hombre(int fuerza, int telequinesis, String telaraña, int vestirAutomatico) {
        super(fuerza, telequinesis);
        this.telaraña = telaraña;
        this.vestirAutomatico = vestirAutomatico;
    }

    public String getTelaraña() {
        return telaraña;
    }

    public void setTelaraña(String telaraña) {
        this.telaraña = telaraña;
    }

    public int getVestirAutomatico() {
        return vestirAutomatico;
    }

    public void setVestirAutomatico(int vestirAutomatico) {
        this.vestirAutomatico = vestirAutomatico;
    }

    @Override
    public void volar() {
        System.out.println("El Hombre araña esta volando");
    }
}