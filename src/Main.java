import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
void main() {
   SwingUtilities.invokeLater(new Runnable() {
       public void run() {
           new MorseCodeTranslatorGUI().setVisible(true);
       }
   });
}
