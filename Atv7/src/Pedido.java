import java.util.ArrayList;
import java.util.List;
public class Pedido {
    private List<ItemPedido> itens;
    
    
    public Pedido() {
        this.itens = new ArrayList<>();
    }
    
   
    public class ItemPedido {
        private String nomeProduto;
        private int quantidade;
        private double precoUnitario;
        
     
        public ItemPedido(String nomeProduto, int quantidade, double precoUnitario) {
            this.nomeProduto = nomeProduto;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
        }
       
        public double calcularSubtotal() {
            return quantidade * precoUnitario;
        }
        

        public String getNomeProduto() {
            return nomeProduto;
        }
        
        public int getQuantidade() {
            return quantidade;
        }
        
        public double getPrecoUnitario() {
            return precoUnitario;
        }
        
     
        public void exibirItem() {
            System.out.printf("📦 %s | Qtd: %d | R$ %.2f cada | Subtotal: R$ %.2f\n",
                nomeProduto, quantidade, precoUnitario, calcularSubtotal());
        }
    }
    

    public void adicionarItem(String nomeProduto, int quantidade, double precoUnitario) {
     
        if (quantidade <= 0) {
            System.out.println("❌ Erro: Quantidade deve ser maior que zero!");
            return;
        }
        if (precoUnitario < 0) {
            System.out.println("❌ Erro: Preço unitário não pode ser negativo!");
            return;
        }
        
        ItemPedido novoItem = new ItemPedido(nomeProduto, quantidade, precoUnitario);
        itens.add(novoItem);
        System.out.printf("✅ Item adicionado: %s (Qtd: %d, Preço: R$ %.2f)\n",
            nomeProduto, quantidade, precoUnitario);
    }

    public double valorTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.calcularSubtotal();
        }
        return total;
    }
    
  
    public void exibirPedido() {
        if (itens.isEmpty()) {
            System.out.println("🛒 O pedido está vazio!");
            return;
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🛒 DETALHES DO PEDIDO");
        System.out.println("=".repeat(60));
        
        for (int i = 0; i < itens.size(); i++) {
            System.out.printf("%d. ", i + 1);
            itens.get(i).exibirItem();
        }
        
        System.out.println("-".repeat(60));
        System.out.printf("💰 VALOR TOTAL: R$ %.2f\n", valorTotal());
        System.out.println("=".repeat(60));
    }
    
    public List<ItemPedido> getItens() {
        return new ArrayList<>(itens); 
    }
    

    public void removerItem(int indice) {
        if (indice >= 0 && indice < itens.size()) {
            ItemPedido itemRemovido = itens.remove(indice);
            System.out.printf("🗑️  Item removido: %s\n", itemRemovido.getNomeProduto());
        } else {
            System.out.println("❌ Índice inválido!");
        }
    }
    
    public void limparPedido() {
        itens.clear();
        System.out.println("🧹 Pedido limpo!");
    }

    public int getQuantidadeTotalItens() {
        int total = 0;
        for (ItemPedido item : itens) {
            total += item.getQuantidade();
        }
        return total;
    }
}