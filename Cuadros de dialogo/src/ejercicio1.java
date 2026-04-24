/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import javax.swing.JOptionPane;

public class ejercicio1 {
    public static void main(String[]args){
        String usuarioCorrecto="admin";
        String claveCorrecta="1234";
        
        String usuario= JOptionPane.showInputDialog("Ingrese usuario: ");
        String clave= JOptionPane.showInputDialog("Ingrese clave: ");
        
        if (usuario.equals(usuarioCorrecto)&& clave.equals(claveCorrecta)){
            JOptionPane.showMessageDialog(null,"Bienvenido "+usuario);
        } else{
            JOptionPane.showMessageDialog(null,"Datos Incorrectos");
        }
    }
}
