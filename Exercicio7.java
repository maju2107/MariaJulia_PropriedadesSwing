import javax.swing.* ;
import java.awt.*;
import java.awt.event.*;

public class Exercicio7 {
    public static void main (String[] args){
           // Criação do frame (janela)
        JFrame frame = new JFrame("Exercício 5");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fechar e não continuar processando
        frame.setLocationRelativeTo(null); // centralizar

        JPanel painel = new JPanel();

        String[] paises = {"Brasil", "Argentina","Chile"};
        JComboBox<String> comboBox = new JComboBox<>(paises);

        comboBox.setSelectedIndex(1); // define a Argentina como op padrão
        JLabel resultado= new JLabel ("País selecionado: Argentina");

        comboBox.addItemListener(new ItemListener(){ // detecta mudanças de estado
            public void itemStateChanged(ItemEvent e) { 
                if (e.getStateChange() == ItemEvent.SELECTED) { // se houver mudanças, pega qual item está sendo selecionado no evento e depois muda a Label
                    String selecionado = (String) comboBox.getSelectedItem();
                    resultado.setText("País selecionado:" + selecionado);
                }
            }
        });

        painel.add(comboBox);
        painel.add(resultado);

        frame.add(painel);

        frame.setVisible(true);
    }
}