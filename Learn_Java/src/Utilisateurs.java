import javax.swing.*;
import java.awt.*;

public class Utilisateurs extends JFrame {

    public Utilisateurs() {
        setTitle("Utilisateurs");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600,500);
        setResizable(false);
        setLocationRelativeTo(null);

        setVisible(true);

        JLabel lblNewLabel = new JLabel("Utilisateur");
        lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel.setBounds(30, 20, 200, 15);
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 40));
        lblNewLabel.setVisible(true);
        lblNewLabel.setOpaque(true);

        JLabel lblNewLabel_1 = new JLabel("Nom");
        JLabel lblNewLabel_2 = new JLabel("Prenom");
        JLabel lblNewLabel_3 = new JLabel("Email");


        JTextField nom = new JTextField("Nom");
        JTextField prenom = new JTextField("Prenom");
        JTextField email = new JTextField("Email");


       this.add(lblNewLabel);
       this.setVisible(true);
    }
}
