public class Banco {
    public String nome;
    public String cpf;
    public double saldo;

    public Banco(String novoNome, String novoCPF, double novoSaldo){
        this.setNome = novoNome;
        this.cpf = novoCPF;
        this.saldo = novoSaldo;
    }
    public Banco() {
        this.setNome = "Sem nome";
        this.cpf = "Nem Nasceu";
        this.saldo = 0;
    }
    public String getNome(){
        return nome;
    }
    public void setNome(String novoNome){
        this.nome = novoNome;
    }
}
