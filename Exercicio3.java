import javax.swing.* ;
import java.awt.*;

public class Exercicio3 {

    public static void main (String[] args) {
          // Criação do frame (janela)
        JFrame frame = new JFrame("Exercício 2");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fechar e não continuar processando
        frame.setLocationRelativeTo(null);

        JTextArea textoLongo = new JTextArea(20,40);
        textoLongo.setText("Digite sua dúvidas aqui...");
        textoLongo.setFont(new java.awt.Font("Times New Roman",java.awt.Font.PLAIN, 12));
        textoLongo.setLineWrap(true); // quebra de linha automática
        textoLongo.setWrapStyleWord(true); // quebra palavra por palavra ao invés de caracter

        JScrollPane scroll = new JScrollPane(textoLongo);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        frame.add(scroll);
    }
}