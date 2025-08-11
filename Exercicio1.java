import javax.swing.*;
import java.awt.*;
import javax.swing.border.Border;

public class Exercicio1 {

    public static void main(String[] args) {
        // Criação do frame (janela)
        JFrame frame = new JFrame("Exercício 1");
        frame.setSize(300,200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fechar e não continuar processando
        frame.setLayout(new FlowLayout());

        JPanel painel = new JPanel(); // cria o painel
       

        painel.setBackground(Color.GREEN);

        Border bordaPainel = BorderFactory.createTitledBorder("Painel de Controle"); // cria a borda com título
      
        painel.setBorder(bordaPainel);

        JButton botao = new JButton("Clique Aqui!"); // cria o botão Clique Aqui!
        botao.setBackground(Color.YELLOW);

        painel.add(botao); // add o botão ao painel

        frame.add(painel); // add o painel a janela(frame)

        frame.setVisible(true); // torna a janela visível
    }
}