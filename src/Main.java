import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Veiculo> lista = new ArrayList<>();
        lista.add(new Carro("BVV8J41", "BYD", 4));
        lista.add(new Moto("WW24399", "Honda", 1200));
        lista.add(new Carro("GGH8F36", "BMW", 4));
        lista.add(new Moto("PDS9Y11", "Yamaha", 1200));

        for (Veiculo veiculo: lista){
            System.out.println(veiculo);
        }
    }
}
