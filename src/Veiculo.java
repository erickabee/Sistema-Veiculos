public class Veiculo {
       String placa;
    private String marca;

    public Veiculo(String placa, String marca) {
        this.placa = placa;
        this.marca = marca;
    }

    public void exibirDados(){
        System.out.println("Marca: " + marca);
        System.out.println("Placa: " + placa);
    }

    @Override
    public String toString() {
        return "Veiculo{" +
                "placa='" + placa + '\'' +
                ", marca='" + marca + '\'' +
                '}';
    }
}
