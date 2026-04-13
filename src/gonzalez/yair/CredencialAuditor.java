package gonzalez.yair;

public class CredencialAuditor {

    private int longitud;
    private  String password;

    public CredencialAuditor(int longitud){
        this.longitud = longitud;
        this.password = generarPassword(); // Nace con la contraseña ya creada
    }
    public String generarPassword(){
        String passTemporal = "";

        for (int i = 0; i < longitud; i++) {

            //Tipo 1, 2 o 3
            int tipoCaracter = (int)(Math.random() * 3) +1;

            if (tipoCaracter == 1){

                // Rango ASCII: 65 al 90 (Usamos 91 como límite superior exclusivo)
                int numeroAleatorio = (int) (Math.random() * (91 - 65) + 65);
                char letra = (char) numeroAleatorio;
                passTemporal += letra; // Lo pegamos a la caja

            } else if (tipoCaracter == 2) {

                // Rango ASCII: 97 al 122 (Usamos 123 como límite superior exclusivo)
                int numeroAleatorio = (int) (Math.random() * (123 - 97) + 97);
                char letra = (char) numeroAleatorio;
                passTemporal += letra; // Lo pegamos a la caja
            } else {

                // Rango ASCII: 48 al 57 (Usamos 58 como límite superior exclusivo)
                int numeroAleatorio = (int) (Math.random() * (58 - 48) + 48);
                char letra = (char) numeroAleatorio;
                passTemporal += letra; // Lo pegamos a la caja
            }
        }
        return passTemporal;
    }

    public  String evaluarSeguridad(){
        // Contadores de Auditoria
        int numMayusculas = 0;
        int numMinusculas = 0;
        int numNumeros = 0;

        //Escaneamos la contraseña para evaluar las letras que contiene
        for (int i = 0; i < password.length(); i++) {
            //extraemos el caracter de la posicion "i"
            char caracter = password.charAt(i);

            //Clasificamos el caracter
            if(Character.isUpperCase(caracter)){

                numMayusculas++;
            } else if (Character.isLowerCase(caracter)) {

                numMinusculas++;

            } else if (Character.isDigit(caracter)) {

                numNumeros++;
            }
        }
        if (numNumeros >5 && numMinusculas >= 1 && numMayusculas > 2){
            return "Contraseña segura";
        }else {
            return "Contraseña debil";
        }
    }

}
