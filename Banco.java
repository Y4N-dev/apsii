public class Banco {
    public String nome;
    public String cpf;
    public double saldo;

    public Banco(String novoNome, String novoCPF, double novoSaldo){
        this.nome = novoNome;
        this.cpf = novoCPF;
        this.saldo = novoSaldo;
    }
    public Banco() {
        this.nome = "Sem nome";
        this.cpf = "Nem Nasceu";
        this.saldo = 0;
    }
    public Banco(String novoNomeUm, String novoCPFUm, double novoSaldoUm) {
        this.nome = novoNomeUm;
        this.cpf = novoCPFUm;
        this.saldo = novoSaldoUm;
    }
}
