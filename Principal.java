public class Principal {

    public static void main(String[] args){
        Banco b1 = new Banco ("Yan", "9999", 10);
        Banco b2 = new Banco ();
        Banco b3 = new Banco ("Cleiton", "1000", 9);

        System.out.println(b1.saldo);
        b2.saldo = 1000;
        System.out.println(b2.saldo);

        System.out.println(b3.nome);
        b3.nome = "Enzo";
        System.out.println(b3.nome);

    }

}
