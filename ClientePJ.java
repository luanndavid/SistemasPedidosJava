package TAREFA2;

public class ClientePJ extends Cliente{
    private String cnpj;

    //chamar o construtor do pai
    public ClientePJ(String nome, String email, String cnpj){
        super(nome, email);  // pegando os atributos da classe pai Cliente
        this.cnpj = cnpj;

        //o super tem que vir em primeiro lugar no construtor
    }
    public String getCnpj() {
        return cnpj;
    }
}
