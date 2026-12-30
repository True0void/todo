import javax.swing.*;
import java.awt.*;


public class apps{
    private static int compteur = 1;


    public static void main(String[]args){


        JFrame fenetre = new JFrame("fentre 1");
        //main windows
        fenetre.setSize(300, 300);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.setLocationRelativeTo(null);


        JTextField input = new JTextField("Enter your task : ",15);
        //String texte = new input.champ

        JButton button = new JButton("appuie sur moi");



        button.addActionListener(e ->{

            compteur++ ;
            System.out.println("Encoche bonne  : " + compteur);


        });


        JLabel fond = new JLabel(new ImageIcon("jpg"));
        fond.setLayout(new BorderLayout());
        //fenetre.getContentPane().setBackground(Color.MAGENTA);
        fenetre.setContentPane(fond);




        //text
        JLabel text2 = new JLabel("text 1");
        JLabel text1 = new JLabel("Welcome to the tools");


        //visible
        text2.setVisible(true);
        text1.setVisible(true);
        button.setVisible(true);
        input.setVisible(true);


        text2.setHorizontalAlignment(JLabel.CENTER);
        text1.setHorizontalAlignment(JLabel.CENTER);

        //add
        fenetre.add(text2, BorderLayout.EAST);
        fenetre.add(text1,BorderLayout.SOUTH);
        fenetre.add(button,BorderLayout.NORTH);
        fenetre.add(input,BorderLayout.CENTER);




        fenetre.setVisible(true);
    }

}
