

    public static void main(String[] args)
    {
    Carro meuCarro = new Carro("Toyota", "Corolla", 4);
    Motocicleta minhaMoto = new Motocicleta("Honda", "CB 500", 500);
    System.out.println("--- Ações com o Carro ---");

    meuCarro.ligar();
    meuCarro.abrirPortaMala();
    meuCarro.desligar();

    System.out.println("\n--- Ações com a Motocicleta ---");
    minhaMoto.ligar();
    minhaMoto.empinar();
    minhaMoto.desligar();

    }
