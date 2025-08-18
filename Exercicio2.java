import javax.swing.* ;
import java.awt.*;

public class Exercicio2 {

    public static void main(String[] args) {
         // Criação do frame (janela)
        JFrame frame = new JFrame("Exercício 2");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fechar e não continuar processando
        frame.setLocationRelativeTo(null);

        // Cria o JTabbedPane
        JTabbedPane painelAbas = new JTabbedPane();

        // Aba 1
        JPanel aba1 = new JPanel();
        aba1.setBackground(Color.PINK); // muda a cor de fundo para rosa
        aba1.add(new JLabel("Bem-Vindo às Configurações!")); /// add a label

        ImageIcon config = new ImageIcon("./assets/config.png"); // pega a img e coloca como ícone 
        painelAbas.addTab("Configurações", config, aba1, "Essa é a Aba de Configurações"); // add no conjunto de abas o título da aba + o icon  + aba1 + sua descrição

        // Aba 2
        JPanel aba2 = new JPanel();
        aba2.setBackground(Color.BLUE);

        JTextField campoNome = new JTextField(30);
        aba2.add(new JLabel("Digite seu nome:"));
        aba2.add(campoNome);
        
        ImageIcon perfil = new ImageIcon("./assets/perfil.png");
        painelAbas.addTab("Perfil", perfil, aba2, "Essa é a Aba do Perfil");

        // Aba 3
        JPanel aba3 = new JPanel();
        aba3.setBackground(Color.GREEN);

        JTextArea textoLongo = new JTextArea(20,40); // criando a TextArea
        textoLongo.setText("Digite sua dúvidas aqui...");
        textoLongo.setFont(new java.awt.Font("Times New Roman",java.awt.Font.PLAIN, 12)); // definir a fonte 
        textoLongo.setLineWrap(true); // quebra de linha automática
        textoLongo.setWrapStyleWord(true); // quebra palavra por palavra ao invés de caracter

        JScrollPane scroll = new JScrollPane(textoLongo);  // Usa-se o ScrollPane pois o TextArea não tem rolagem automática por padrão, além disso como vai ser uma área de multilinhas é interessante colocar uma barra de rolagem para melhor experiência do usuário
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);   // estabelecer que scroll vai ser apenas verticalmente
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        aba3.add(scroll);

        ImageIcon ajuda = new ImageIcon("./assets/ajuda.png");
        painelAbas.addTab("Ajuda", ajuda, aba3, "Essa é a Aba de Ajuda");
       
        frame.add(painelAbas); // add o conjunto de abas ao frame

        frame.setVisible(true); // torna a janela visível
    }
}


