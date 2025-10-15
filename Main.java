public class Main {
       public static void main(String[] args) {
           Hombre hombreAraña = new Hombre(50, 30, "Telaraña fuerte", 1);
           System.out.println("Propiedades de Hombre:");
           System.out.println("Fuerza: " + hombreAraña.getFuerza());  
           System.out.println("Telequinesis: " + hombreAraña.getTelequinesis());
           System.out.println("Telaraña: " + hombreAraña.getTelaraña());
           hombreAraña.volar();
           Hello helloKitty = new Hello(0, 0, 100, 50);
           System.out.println("Propiedades de Hello:");
           System.out.println("Fuerza: " + helloKitty.getFuerza());
           System.out.println("Telequinesis: " + helloKitty.getTelequinesis());
           System.out.println("Barrera de Amor: " + helloKitty.getBarreraAmor());
           System.out.println("Electricidad: " + helloKitty.getElectricidad());
           helloKitty.volar();
           Kell kellell = new Kell(100, 80, 50, 90);
           System.out.println("Propiedades de Kell-ell:");
           System.out.println("Fuerza: " + kellell.getFuerza());
           System.out.println("Telequinesis: " + kellell.getTelequinesis());
           System.out.println("Velocidad: " + kellell.getVelocidad());
           System.out.println("Vision Lacer: " + kellell.getVisionLacer());
           kellell.volar();
       }
   }