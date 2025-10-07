public class Moto extends Veiculo {
     private int cilindradas;
    
    public Moto(String marca, String modelo, int cilindradas) {
        super(marca, modelo);
        this.cilindradas = cilindradas;
    }
    
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Tipo: Moto, Cilindradas: " + cilindradas);
        System.out.println("...");
    }
}
