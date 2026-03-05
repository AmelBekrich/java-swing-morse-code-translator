import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MorseCodeTranslatorGUI extends JFrame implements KeyListener {
    private MorseCodeController morseCodeController;

    private JTextArea inputTextArea, outputTextArea;

    public MorseCodeTranslatorGUI() {
        setSize(new Dimension(1000, 500));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.decode("#c7e9ff"));

        morseCodeController = new MorseCodeController();
        addGUIComponents();
    }

    private void addGUIComponents() {
        JLabel titleLabel = new JLabel("Morse Code Translator");
        titleLabel.setFont(new Font("Helvetica", Font.BOLD, 24));
        titleLabel.setForeground(Color.black);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBounds(350,0,300,60);

        JLabel textInputLabel = new JLabel("Input Morse Code:");
        textInputLabel.setForeground(Color.black);
        textInputLabel.setFont(new Font("Helvetica", Font.BOLD, 16));
        textInputLabel.setBounds(20,80,150,20);

        inputTextArea = new JTextArea();
        inputTextArea.setFont(new Font("Helvetica", Font.PLAIN, 20));
        inputTextArea.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        inputTextArea.setLineWrap(true);
        inputTextArea.setWrapStyleWord(true);
        inputTextArea.addKeyListener(this);
        inputTextArea.setBounds(20,120,380,300);
        JScrollPane scrollPane = new JScrollPane(inputTextArea);
        scrollPane.setBounds(400,120,10,300);

        JLabel morseCodeLabel = new JLabel("Morse Code:");
        morseCodeLabel.setFont(new Font("Helvetica", Font.BOLD, 16));
        morseCodeLabel.setForeground(Color.black);
        morseCodeLabel.setBounds(800,80,150,20);

        outputTextArea = new JTextArea();
        outputTextArea.setFont(new Font("Helvetica", Font.BOLD, 20));
        outputTextArea.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        outputTextArea.setLineWrap(true);
        outputTextArea.setWrapStyleWord(true);
        outputTextArea.setEditable(false);
        outputTextArea.setBounds(580,120,370,300);
        JScrollPane morseScrollPane = new JScrollPane(outputTextArea);
        morseScrollPane.setBounds(950,120,10,300);


        add(scrollPane);
        add(morseScrollPane);
        add(morseCodeLabel);
        add(inputTextArea);
        add(outputTextArea);
        add(titleLabel);
        add(textInputLabel);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(e.getKeyCode() != KeyEvent.VK_SHIFT) {
            String inputText = inputTextArea.getText();
            outputTextArea.setText(morseCodeController.translateToMorseCode(inputText));
        }
    }
}
