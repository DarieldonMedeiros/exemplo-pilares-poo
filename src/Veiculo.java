public abstract class Veiculo {
    private String chassi;

    public String getChassi() {
        return chassi;
    }

    public void setChassi(String chassi) {
        this.chassi = chassi;
    }
    // Abstração (Todas as filhas terão que implementar a função ligar())
    public abstract void ligar();
}
