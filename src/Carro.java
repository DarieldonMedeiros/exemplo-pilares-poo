public class Carro extends Veiculo{

    public void ligar(){
        // Encapsulamento
        confereCambio();
        conferirCombustivel();
        System.out.println("Carro Ligado!");
    }

    private void conferirCombustivel(){
        System.out.println("Conferindo combust");
    }

    private void confereCambio(){
        System.out.println("Conferindo câmbio em P");
    }


}
