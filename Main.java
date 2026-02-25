import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        // 1. Configuração da Janela
        JFrame janela = new JFrame("Cadastro de Alunos");
        janela.setSize(400, 300);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        
        // Layout principal: 4 linhas (Nome, CPF, Curso e Botões)
        janela.setLayout(new GridLayout(4, 2, 10, 10));

        // 2. Campos de Texto
        janela.add(new JLabel("  Nome:"));
        janela.add(new JTextField());

        janela.add(new JLabel("  CPF:"));
        janela.add(new JTextField());

        janela.add(new JLabel("  Curso:"));
        janela.add(new JTextField());

        // 3. Painel para os Botões (Para ficarem lado a lado)
        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new FlowLayout()); // Organiza os botões em linha

        JButton btnInserir = new JButton("Inserir");
        JButton btnCancelar = new JButton("Cancelar");

        painelBotoes.add(btnInserir);
        painelBotoes.add(btnCancelar);

        // 4. Adiciona o painel de botões na última linha da janela
        janela.add(new JLabel("")); // Pula a primeira coluna da última linha
        janela.add(painelBotoes);  // Coloca os dois botões na segunda coluna

        // 5. Exibir
        janela.setVisible(true);
    }
}