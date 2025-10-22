import javax.swing.*;

public class Input01 {
    public static void main(String[] args) {
        //Create a JOptionPane.
        String nameMesagge = "Hi! What's your name?";
        String nombre = JOptionPane.showInputDialog(nameMesagge);
        String nombreTwo = (String)JOptionPane.showInputDialog(null,
                nameMesagge,
                "Titulo de dialogo",
                2,
                null,
                null,
                "Responde en este campo");



        String edadMessage = "How old are you?";
        int age = Integer.parseInt(JOptionPane.showInputDialog(null,
                edadMessage,"Pregunta",2 ));

        System.out.println(nombre);
        System.out.println(nombre.getClass().getSimpleName());
        System.out.println(age);
        System.out.println(nombreTwo);





        

        
    }
}
