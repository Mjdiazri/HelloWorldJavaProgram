import javax.swing.JOptionPane;
import java.sql.SQLOutput;

public class JavaLibsPractice {

    public static void main(String[] args) {
        // TODO code application logic here
        //Mensajes
        String initialMessage = "Bienvenido a historias para dormir. A continuacion leera una hermosa historia, " +
                "pero antes, por favor conteste las siguientes preguntas:";
        JOptionPane.showMessageDialog(null,initialMessage);
        String name = JOptionPane.showInputDialog("Please enter your name");
        int numSuerte = Integer.parseInt(JOptionPane.showInputDialog("Cual es tu numero de la suerta?"));
        double precio = Double.parseDouble(JOptionPane.showInputDialog("Cual es la mitad de 9?"));
        int edad = Integer.parseInt(JOptionPane.showInputDialog("Cuantos años tienes?"));

        String middleMessage = "Gracias por responder, vamos por la historia";
        JOptionPane.showMessageDialog(null,middleMessage);
        String history = "Habia una vez, una brujita que queria hacer muchas pociones n\\para crear cosas nuevas. Pero era muy mala para saber la cantidad que n\\de ingredientes que debia poner. Para hacer sus pociones, tenia un dado n\\y siempre lo lanzaba para saber que cantidad poner: ";
        String
        System.out.println(name);
        System.out.println(numSuerte);
        System.out.println(precio);
        System.out.println(edad);


     
    }   
}