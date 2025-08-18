import javax.swing.* ;
import java.awt.*;

public class Exercicio6 {
    
    public static void main (String[] args){
         // Criação do frame (janela)
        JFrame frame = new JFrame("Exercício 6");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fechar e não continuar processando
        frame.setLocationRelativeTo(null); // centralizar

        // Criação dos painéis
        JPanel painelEsquerdo = new JPanel();
        painelEsquerdo.setBackground(Color.RED);
        painelEsquerdo.add(new JLabel("Esquerda"));

        JPanel painelDireito = new JPanel();
        painelDireito.setBackground(Color.BLUE);
        painelDireito.add(new JLabel("Direita"));

        // Cria o JSplitPane horizontal (divide esquerad e direita)
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, painelEsquerdo, painelDireito);


        splitPane.setDividerSize(10); // define o tamanho da faixa divisória

        frame.add(splitPane);

        frame.setVisible(true);

          splitPane.setDividerLocation(0.4); // define a posição do divisor como 40%
    }
}