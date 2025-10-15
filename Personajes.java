// En un reino lejano, diferentes tipos de personajes habitan y cada uno guarda un secreto. Todos comparten rasgos comunes 
// que los hacen 
// parte del mismo mundo, pero a la hora de actuar, cada uno responde de manera única: algunos sorprenden con su fuerza, otros
//  con su inteligencia, y otros con habilidades inesperadas.

// Sin embargo, no cualquiera puede modificar sus datos más importantes, ya que están protegidos bajo reglas estrictas que 
// solo permiten cambios de forma controlada.

// Tu misión es crear en Java un programa que modele este mundo de personajes, asegurando que:

// Los aspectos comunes estén organizados en un mismo lugar.

// Cada tipo de personaje pueda expresar sus propias variaciones en las acciones.

// La información delicada esté resguardada para que no cualquiera la manipule directamente.

public class Personajes {
    private int fuerza; 
    private int telequinesis; 

    public Personajes(int fuerza, int telequinesis) {
        this.fuerza = fuerza;
        this.telequinesis = telequinesis;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza; 
    }

    public int getTelequinesis() {
        return telequinesis;
    }

    public void setTelequinesis(int telequinesis) {
        this.telequinesis = telequinesis;
    }

    public void volar() {
        System.out.println("El personaje esta volando");
    }
}