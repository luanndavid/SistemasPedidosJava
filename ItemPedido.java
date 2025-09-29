package TAREFA2;
public class ItemPedido {
    //Produto está dentro de ItemPedido
    private Produto produto;
    private int quantidade;

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }
    public int getQuantidade() {
        return quantidade;
    }

    double getSubtotal(){
        return produto.getPreco() * quantidade;
    }

}