public class Autodromo {
    public static void main(String[] args) {
        Carro jeep = new Carro();
        jeep.setChassi("897897");
        jeep.ligar();

        Moto z400 = new Moto();
        z400.setChassi("945353");
        z400.ligar();

        // A classe pai via polimorfismo pode acessar os métodos das filhas

    }
}
