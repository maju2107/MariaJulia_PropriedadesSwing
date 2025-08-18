import javax.swing.* ;
import java.awt.*;
import java.text.ParseException;
import javax.swing.text.*;

public class Exercicio4 {
    public static void main (String[] args) throws ParseException{

        // Criação do frame (janela)
        JFrame frame = new JFrame("Exercício 4");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fechar e não continuar processando
        frame.setLocationRelativeTo(null); // centralizar

        JPanel painel = new JPanel(); 

        MaskFormatter mascara = new MaskFormatter("##/##/####"); // o MaskFormatter defini exatamente quais caracteres são permitidos e em que posição devem ficar
        mascara.setPlaceholderCharacter('_'); // preenche os espaços brancos com esse caracter

        JFormattedTextField campoData = new JFormattedTextField(mascara); // cria o campo com a máscara de entrada
       
        painel.add(new JLabel("Data de Nascimento:"));
        painel.add(campoData);

        frame.add(painel);
        frame.setVisible(true);

    }
}