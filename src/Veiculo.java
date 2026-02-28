public class Veiculo {
    // Atributos básicos
    protected String marca;
    protected String modelo;

    public Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void acelerar(){
        System.out.println("pocpocpocpocpoc estamos acelerando! pocpocpocpoc");

    }
    public void ligar(){
        System.out.println("O veículo " + marca + " " + modelo + " ligou.");
    }

    public void desligar(){
        System.out.println("O veículo " + marca + " " + modelo + " desligou.");
    }
}
