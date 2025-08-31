package view;

import javax.swing.JOptionPane;
import controller.KillController;

public class Main {

    public static void main(String[] args) {

        KillController killController = new KillController();
        int opcao = 0;

        while (opcao != 9) {
            String input = JOptionPane.showInputDialog(
                "Menu de Opções:\n" +
                "1 - Listar Processos\n" +
                "2 - Matar Processo por PID\n" +
                "3 - Matar Processo por Nome\n" +
                "9 - Sair"
            );
            if (input == null) {
                opcao = 9;
                continue;
            }
            
            try {
                opcao = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor, digite uma opção numérica válida.");
                continue;
            }

            switch (opcao) {
                case 1:
                    killController.listaProcessos();
                    break;
                case 2:
                    String pid = JOptionPane.showInputDialog("Digite o PID do processo a ser finalizado:");
                    if (pid != null && !pid.isEmpty()) {
                        killController.mataPid(pid);
                    }
                    break;
                case 3:
                    String nome = JOptionPane.showInputDialog("Digite o Nome do processo a ser finalizado:");
                    if (nome != null && !nome.isEmpty()) {
                        killController.mataNome(nome);
                    }
                    break;
                case 9:
                    JOptionPane.showMessageDialog(null, "Aplicação finalizada.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
                    break;
            }
        }
    }
}