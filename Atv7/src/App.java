import java.util.List;
public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("=== 🛒 SISTEMA DE PEDIDOS ===\n");

        Pedido pedido = new Pedido();
        System.out.println("✅ Novo pedido criado!");
        
        System.out.println("\n--- ADICIONANDO ITENS ---");
        pedido.adicionarItem("Teclado Mecânico", 2, 150.00);
        pedido.adicionarItem("Mouse Gamer", 1, 80.00);
        pedido.adicionarItem("Mousepad", 1, 25.50);
        pedido.adicionarItem("Headset", 1, 200.00);

        System.out.println("\n--- TESTE DE VALIDAÇÃO ---");
        pedido.adicionarItem("Produto Inválido", 0, 10.00); 
        pedido.adicionarItem("Produto Inválido 2", 1, -5.00); 

        System.out.println("\n--- RESUMO DO PEDIDO ---");
        pedido.exibirPedido();

        System.out.println("\n--- VALOR TOTAL ---");
        double total = pedido.valorTotal();
        System.out.printf("💳 Valor total do pedido: R$ %.2f\n", total);

        System.out.println("\n--- INFORMAÇÕES ADICIONAIS ---");
        System.out.printf("📊 Quantidade total de itens: %d\n", pedido.getQuantidadeTotalItens());
        System.out.printf("📦 Número de tipos de produtos: %d\n", pedido.getItens().size());
        
        System.out.println("\n--- REMOVENDO ITEM ---");
        pedido.removerItem(1);
        pedido.exibirPedido();
        
    
        System.out.println("\n=== 🆕 SEGUNDO PEDIDO ===");
        Pedido pedido2 = new Pedido();
        pedido2.adicionarItem("Monitor 24\"", 1, 800.00);
        pedido2.adicionarItem("Cabo HDMI", 2, 15.00);
        pedido2.exibirPedido();
        
        System.out.println("\n--- CÁLCULOS INDIVIDUAIS ---");
        List<Pedido.ItemPedido> itens = pedido.getItens();
        if (!itens.isEmpty()) {
            Pedido.ItemPedido primeiroItem = itens.get(0);
            System.out.printf("Calculando subtotal do primeiro item (%s):\n", 
                primeiroItem.getNomeProduto());
            System.out.printf("Quantidade: %d × Preço: R$ %.2f = Subtotal: R$ %.2f\n",
                primeiroItem.getQuantidade(), primeiroItem.getPrecoUnitario(),
                primeiroItem.calcularSubtotal());
        }
        
        System.out.println("\n=== 🏁 FIM DO SISTEMA ===");
    }
}