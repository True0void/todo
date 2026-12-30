import javax.swing.*;
import java.awt.*;
import java.nio.file.*;
import java.io.IOException;

public class apps{
    private static int compteur = 1;


    public static void main(String[]args){








        JFrame fenetre = new JFrame("fentre 1");
        //main windows
        fenetre.setSize(300, 300);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.setLocationRelativeTo(null);


        JTextField input = new JTextField("Enter your task : ",15);
        String texte = input.getText();
        input.setText("");

        JButton button = new JButton("appuie sur moi");

        JButton todo = new JButton("valider : ");

        button.addActionListener(e ->{
            try {

                Path chemin = Paths.get("taches.txt");
                String contenu = ("coder , projet website ");
                Files.writeString(chemin, contenu);
                System.out.println("Message bien ecrit ! ");


            }catch(IOException e){
                System.out.println("Erreur : "+e.getMessage());
            }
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
        todo.setVisible(true);
        input.setVisible(true);


        text2.setHorizontalAlignment(JLabel.CENTER);
        text1.setHorizontalAlignment(JLabel.CENTER);

        //add
        fenetre.add(text2, BorderLayout.EAST);
        fenetre.add(text1,BorderLayout.SOUTH);
        fenetre.add(button,BorderLayout.NORTH);
        //fenetre.add(button,BorderLayout.WEST);
        fenetre.add(input,BorderLayout.CENTER);




        fenetre.setVisible(true);
    }

}
