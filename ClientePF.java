package TAREFA2;

public class ClientePF extends Cliente{
    String cpf;

    //chamar o construtor do pai
    public ClientePF(String nome, String email, String cpf) {
        super(nome, email); //o super chama os atributos da classe pai
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }
}
