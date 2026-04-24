
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Pamela
 */
public class ejercicio3 {
    public static void main(String[] args) {

        ImageIcon icono = new ImageIcon("src/polo_1.png"); 
        java.awt.Image img = icono.getImage();
        java.awt.Image imgEscalada = img.getScaledInstance(75, 75, java.awt.Image.SCALE_SMOOTH);
        icono = new ImageIcon(imgEscalada);
        JOptionPane.showMessageDialog(null, "El iconico polo ", "Polo Ralph Lauren", JOptionPane.INFORMATION_MESSAGE, icono);
    }
}
