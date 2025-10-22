import javax.swing.JOptionPane;
import java.sql.SQLOutput;

public class JavaLibsPractice {

    public static void main(String[] args) {
        // TODO code application logic here

        String initialMessage = "Bienvenido a historias para dormir. A continuacion leera una hermosa historia, " +
                "pero antes, por favor conteste las siguientes preguntas:";
        String middleMessage = "Gracias por responder, vamos por la historia";


        JOptionPane.showMessageDialog(null,initialMessage);
        String name = JOptionPane.showInputDialog("Please enter your name");
        int numSuerte = Integer.parseInt(JOptionPane.showInputDialog("Cual es tu numero de la suerte?"));
        Double[] options= {4.5, 4.3, 4.4};
        Object respuesta = JOptionPane.showInputDialog(null,
                "Cual es la mitad de 9?",
                "No se vale adivinar!",
                2,
                null,
                options,
                options[1]);
        double precio = (double) respuesta;
        int edad = Integer.parseInt(JOptionPane.showInputDialog("Cuantos años tienes?"));
        JOptionPane.showMessageDialog(null,middleMessage);

        //History

        String history = "Habia una vez, una brujita llamada "+name + " que queria hacer muchas pociones\ny crear cosas nuevas,pero era muy mala para saber la cantidad\nde ingredientes que debia poner. Para hacer sus pociones, tenia un dado\ny siempre lo lanzaba para saber que cantidad poner. ";
        String history2 = "Un dia, para una pocion su libro le solicitaba agregar 9/2 partes de\n mandragora a la mezcla, para crear algodon de chocolate. Pero como\n la brujita no sabia matematicas, saco su dado y lo lanzo.\n -Saque 6! voy a sumarle mi numero de la suerte: " +numSuerte;
        String history3 = "-Bien! 6 + "+ numSuerte + " da, 54!...Debo agregar 54 cucharadas.\n!PUM! De repente todo exploto, la brujita quedo cubierta por una baba morada.\n-Oh no! no otra vez, Como es posible que tenga " +edad+" años y no pueda sumar.\nCansada de esta situacion,decicio sacar un libro de matematicas y aprender a sumar con su murcielago de confianza.";
        String history4 = "-Con razon -Dijo la brujita todavia cubierta por baba- 6 + " + numSuerte+ " no da 54! da "+ (6 + numSuerte) + ".Decidida volvio a realizar la mezcla. \nSi este libro me dice que necesito 9/2 partes, esto equivale a " + precio + ".\nLa brujita agrego la cantidad indicada y !PUM! comenzo a volar algodon de chocolate por la habitacion.\nComo era tanto algodon, la brujita pudo compartirlo con sus amigos y murcielagos durante 1 mes.\n************************    FIN    ************************";

        JOptionPane.showMessageDialog(null, history);
        JOptionPane.showMessageDialog(null, history2);
        JOptionPane.showMessageDialog(null, history3);
        JOptionPane.showMessageDialog(null, history4);
     
    }   
}