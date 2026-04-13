package gonzalez.yair;

import javax.swing.*;

public class Principal {

    public static void main(String[] args) {


        int tamagnoArray = Integer.parseInt(JOptionPane.showInputDialog("¿Cuantos auditores requieren credencial?"));
        int longitudPass = Integer.parseInt(JOptionPane.showInputDialog("¿De que longitud seran las contraseñas?"));

        CredencialAuditor [] credencial = new CredencialAuditor[tamagnoArray];

        for (int i = 0; i < credencial.length; i++) {

            credencial[i] = new CredencialAuditor(longitudPass);

        }

        for (CredencialAuditor cred: credencial){

            System.out.println(cred.generarPassword() + " "  + cred.evaluarSeguridad());
        }

    }
}
