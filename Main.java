import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
    
        JFrame janela = new JFrame("Tabela cadastro de alunos:");
        janela.setSize(500, 300);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        
        janela.setLayout(new GridLayout(4, 2, 10, 10));

        janela.add(new JLabel("Nome:"));
        janela.add(new JTextField());
        janela.add(new JLabel("CPF:"));
        janela.add(new JTextField());

        janela.add(new JLabel("Curso:"));
        janela.add(new JTextField());

        JPanel panelBotoes = new JPanel();
        panelBotoes.setLayout(new FlowLayout());

        JButton btnInserir = new JButton("Inserir");
        JButton btnCancelar = new JButton("Cancelar");

        panelBotoes.add(btnInserir);
        panelBotoes.add(btnCancelar);

        janela.add(new JLabel(""));
        janela.add(panelBotoes);


        janela.setVisible(true);
    }
}