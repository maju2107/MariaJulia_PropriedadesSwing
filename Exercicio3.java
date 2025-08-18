import javax.swing.* ;
import java.awt.*;

public class Exercicio3 {

    public static void main (String[] args) {
          // Criação do frame (janela)
        JFrame frame = new JFrame("Exercício 3");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fechar e não continuar processando
        frame.setLocationRelativeTo(null); // centralizar

        JPanel painel = new JPanel (); 

        JTextArea textoLongo = new JTextArea(10,30); // criando a TextArea
        textoLongo.setBackground(Color.LIGHT_GRAY);
        textoLongo.setText("Corrigir a atividade com carinho :) ...");
        textoLongo.setFont(new java.awt.Font("Arial",java.awt.Font.PLAIN, 12)); // definir a fonte 
        textoLongo.setLineWrap(true); // quebra de linha automática
        textoLongo.setWrapStyleWord(true); // quebra palavra por palavra ao invés de caracter

        JScrollPane scroll = new JScrollPane(textoLongo);  // Usa-se o ScrollPane pois o TextArea não tem rolagem automática por padrão, além disso como vai ser uma área de multilinhas é interessante colocar uma barra de rolagem para melhor experiência do usuário
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);   // estabelecer que scroll vai ser apenas verticalmente
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        painel.add(scroll);

        frame.add(painel);

        frame.setVisible(true);
    }
}