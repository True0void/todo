import java.awt.Component;
import java.awt.Dimension;
import java.util.*;
import javax.swing.*;
import java.nio.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;



public class file{
    public static void main(String[]args){


        Path fichier = Path.of("notes.txt");
        Files.writeString(fichier, "Salut\n");
    }


        
        var fenetre = new JFrame("Windows");
        fenetre.setSize(300,300);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        var b1 = new JButton("appuie");
        var b2 = new JButton("envoie");
        var i1 = new JTextField();


        var dim = new Dimension(100, 100);
        b1.setPreferredSize(dim);
        b1.setMaximumSize(dim);


        b1.setAlignmentX(Component.CENTER_ALIGNMENT);
        b2.setAlignmentX(Component.CENTER_ALIGNMENT);
        i1.setAlignmentX(Component.CENTER_ALIGNMENT);

        var panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(Box.createVerticalStrut(10));
        panel.add(b1);
        panel.add(Box.createVerticalStrut(10));
        panel.add(b2);
        panel.add(Box.createVerticalStrut(10));
        panel.add(i1);

        fenetre.setContentPane(panel);
        fenetre.setVisible(true);

    }


}
