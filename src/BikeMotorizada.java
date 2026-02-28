public class BikeMotorizada extends Veiculo{
    private double gasolina;

    public BikeMotorizada (String marca, String modelo, double gasolina){
        super(marca, modelo);
        this.gasolina = 50;
    }

    public void acelerar (int litro){
        if (litro > 0 ){
            this.gasolina -= litro;
            System.out.println("pocpocpoc estamos acelerandoooo!!! Estamos com: " + this.gasolina + " litros...");
        }
    }

    public void ligar(){
        System.out.println("O veículo " + marca + " " + modelo + " ligou.");
    }

    public void desligar(){
        System.out.println("O veículo " + marca + " " + modelo + " desligou.");
    }

}
