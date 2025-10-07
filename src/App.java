public class App {
    public static void main(String[] args) throws Exception {
         Veiculo[] veiculos = new Veiculo[4];
        
        veiculos[0] = new Carro("Ford", "Fiesta", 4);
        veiculos[1] = new Moto("Honda", "CG 160", 160);
        veiculos[2] = new Carro("Volkswagen", "Gol", 2);
        veiculos[3] = new Moto("Yamaha", "MT-07", 689);
        
        
        System.out.println("Lista dos Veículos!");
        for (Veiculo veiculo : veiculos) {
            veiculo.exibirInfo();
        }
    
    }
}
