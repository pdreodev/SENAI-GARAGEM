    // O CARRO ESTÁ HERDANO MARCA, MODELO, LIGAR E DESLIGAR

    public class Carro extends Veiculo
    {
        private int numeroDePortas;

        public Carro (String marca, String modelo, int numeroDePortas) {

            super(marca, modelo);
            this.numeroDePortas = numeroDePortas;
        }

        public void abrirPortaMala(){
            System.out.println("O porta-malas do " + modelo + " foi aberto.");

        }


    }
