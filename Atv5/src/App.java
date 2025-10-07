import javax.swing.JOptionPane;

public class App {

    public static void main(String[] args) {
    
        JOptionPane.showMessageDialog(null, 
            "Bem-vindo à Calculadora Simples!\n\n" +
            "Você irá inserir dois números e escolher uma operação.",
            "Calculadora Simples", 
            JOptionPane.INFORMATION_MESSAGE);

        double numero1 = 0, numero2 = 0;
        boolean entradaValida = false;

  
        while (!entradaValida) {
            try {
                String input1 = JOptionPane.showInputDialog(null,
                    "Digite o primeiro número:",
                    "Entrada do Primeiro Número",
                    JOptionPane.QUESTION_MESSAGE);
                
               
                if (input1 == null) {
                    JOptionPane.showMessageDialog(null,
                        "Programa cancelado pelo usuário.",
                        "Cancelado",
                        JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                numero1 = Double.parseDouble(input1);
                entradaValida = true;
                
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                    "Erro: Por favor, digite um número válido!\n" +
                    "Exemplos: 10, 5.5, -3.14",
                    "Entrada Inválida",
                    JOptionPane.ERROR_MESSAGE);
            }
        }

        entradaValida = false;

       
        while (!entradaValida) {
            try {
                String input2 = JOptionPane.showInputDialog(null,
                    "Digite o segundo número:",
                    "Entrada do Segundo Número",
                    JOptionPane.QUESTION_MESSAGE);
                
                // Verifica se o usuário cancelou
                if (input2 == null) {
                    JOptionPane.showMessageDialog(null,
                        "Programa cancelado pelo usuário.",
                        "Cancelado",
                        JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                numero2 = Double.parseDouble(input2);
                entradaValida = true;
                
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                    "Erro: Por favor, digite um número válido!\n" +
                    "Exemplos: 10, 5.5, -3.14",
                    "Entrada Inválida",
                    JOptionPane.ERROR_MESSAGE);
            }
        }

       
        String[] opcoes = {"Adição (+)", "Subtração (-)", "Multiplicação (×)", "Divisão (÷)", "Cancelar"};
        
        int escolha = JOptionPane.showOptionDialog(null,
            "Escolha a operação desejada:\n\n" +
            "Número 1: " + numero1 + "\n" +
            "Número 2: " + numero2,
            "Escolha da Operação",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            opcoes,
            opcoes[0]);

        
        if (escolha == 4 || escolha == JOptionPane.CLOSED_OPTION) {
            JOptionPane.showMessageDialog(null,
                "Programa cancelado pelo usuário.",
                "Cancelado",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        double resultado = 0;
        String operacao = "";
        boolean operacaoValida = true;

        try {
            switch (escolha) {
                case 0: 
                    resultado = numero1 + numero2;
                    operacao = "+";
                    break;
                    
                case 1:
                    resultado = numero1 - numero2;
                    operacao = "-";
                    break;
                    
                case 2:
                    resultado = numero1 * numero2;
                    operacao = "×";
                    break;
                    
                case 3: 
                    if (numero2 == 0) {
                        throw new ArithmeticException("Divisão por zero!");
                    }
                    resultado = numero1 / numero2;
                    operacao = "÷";
                    break;
                    
                default:
                    operacaoValida = false;
            }
        } catch (ArithmeticException e) {
            JOptionPane.showMessageDialog(null,
                "Erro matemático: " + e.getMessage() + "\n\n" +
                "Não é possível dividir por zero!",
                "Erro na Operação",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

     
        if (operacaoValida) {
            
            String resultadoFormatado;
            if (resultado == (long) resultado) {
                resultadoFormatado = String.format("%d", (long) resultado);
            } else {
                resultadoFormatado = String.format("%.4f", resultado);
            }
            
            String mensagemResultado = String.format(
                "💡 **Resultado da Operação** 💡\n\n" +
                "%.2f %s %.2f = %s\n\n" +
                "--- Detalhes ---\n" +
                "• Primeiro número: %.2f\n" +
                "• Segundo número: %.2f\n" +
                "• Operação: %s",
                numero1, operacao, numero2, resultadoFormatado,
                numero1, numero2, getNomeOperacao(escolha));
            
            JOptionPane.showMessageDialog(null,
                mensagemResultado,
                "Resultado da Calculadora",
                JOptionPane.INFORMATION_MESSAGE);
        }

     
        int continuar = JOptionPane.showConfirmDialog(null,
            "Deseja fazer outro cálculo?",
            "Continuar?",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
            
        if (continuar == JOptionPane.YES_OPTION) {
            
            main(args);
        } else {
            JOptionPane.showMessageDialog(null,
                "Obrigado por usar a Calculadora Simples! 👋",
                "Encerramento",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    

    private static String getNomeOperacao(int escolha) {
        switch (escolha) {
            case 0: return "Adição";
            case 1: return "Subtração";
            case 2: return "Multiplicação";
            case 3: return "Divisão";
            default: return "Desconhecida";
        }
    }
}