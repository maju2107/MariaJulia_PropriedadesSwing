import javax.swing.* ;
import java.awt.*;
import java.awt.event.*;

public class Exercicio5 {
    public static void main (String[] args){
          // Criação do frame (janela)
        JFrame frame = new JFrame("Exercício 5");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fechar e não continuar processando
        frame.setLocationRelativeTo(null); // centralizar

        JPanel painel= new JPanel();

         //Botão
        JRadioButton generoMasculino = new JRadioButton("Masculino");
        JRadioButton generoFeminino = new JRadioButton("Feminino");
        JRadioButton generoOutro = new JRadioButton ("Outro");

        generoMasculino.setBackground(Color.MAGENTA); // cor de fundo do botão
        generoFeminino.setBackground(Color.MAGENTA);
        generoOutro.setBackground(Color.MAGENTA);

        generoMasculino.setOpaque(true);  // torna o botão opaco
        generoFeminino.setOpaque(true);
        generoOutro.setOpaque(true);

        generoMasculino.setBorder(BorderFactory.createEmptyBorder()); // remove a borda interna
        generoFeminino.setBorder(BorderFactory.createEmptyBorder());
        generoOutro.setBorder(BorderFactory.createEmptyBorder());

        ButtonGroup selecaoDeGenero = new ButtonGroup();
        selecaoDeGenero.add(generoMasculino);
        selecaoDeGenero.add(generoFeminino);
        selecaoDeGenero.add(generoOutro);

        painel.add(generoMasculino);
        painel.add(generoFeminino);
        painel.add(generoOutro);


        JButton visualizar = new JButton(" Visualizar");
        JLabel mostrarOp = new JLabel (" "); // Label em branco para ser atualizada conforme seleciona-se os botões

        visualizar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                if (generoMasculino.isSelected()){                      // vê qual op foi selecionada
                    mostrarOp.setText("Você selecionou: Masculino");
                } else if(generoFeminino.isSelected()){
                    mostrarOp.setText("Você selecionou: Feminino");
                } else if(generoOutro.isSelected()){
                    mostrarOp.setText("Você selecionou: Outro");
                } else{
                    mostrarOp.setText("Nenhuma opção foi selecionada");
                }
            }
        });

        painel.add(visualizar);
        painel.add(mostrarOp);

        frame.add(painel);

        frame.setVisible(true);

    }
}