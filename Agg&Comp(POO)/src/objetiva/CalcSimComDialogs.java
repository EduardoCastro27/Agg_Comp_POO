package objetiva;

import javax.swing.JOptionPane;

public class CalcSimComDialogs {
    public static void main(String[] args) {
        try {
            double num1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro numero:"));
            double num2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo numero:"));

            String[] opcoes = {"+", "-", "*", "/"};
            int escolha = JOptionPane.showOptionDialog(null, "Escolha a operacao:", "Calculadora", 
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opcoes, opcoes[0]);

            double resultado = 0;
            boolean erro = false;

            switch (escolha) {
                case 0:
                    resultado = num1 + num2;
                    break;
                case 1:
                    resultado = num1 - num2;
                    break;
                case 2:
                    resultado = num1 * num2;
                    break;
                case 3:
                    if (num2 != 0) {
                        resultado = num1 / num2;
                    } else {
                        JOptionPane.showMessageDialog(null, "Erro: Divisao por zero nao e permitida.");
                        erro = true;
                    }
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Operacao invalida.");
                    erro = true;
            }

            if (!erro) {
                JOptionPane.showMessageDialog(null, "O resultado e: " + resultado);
            }

        
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro: Entrada invalida. Por favor, insira numeros validos.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ocorreu um erro inesperado: " + e.getMessage());
        }
    }
}