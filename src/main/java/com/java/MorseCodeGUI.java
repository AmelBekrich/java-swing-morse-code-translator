package com.java;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MorseCodeGUI extends JFrame implements KeyListener {
    private MorseCodeController morseCodeController;

    private JTextArea inputTextArea, morseCodeTextArea;

    public MorseCodeGUI() {
        setSize(new Dimension(800,400));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.decode("#bdbdbd"));

        morseCodeController = new MorseCodeController();
        addGuiComponents();
    }

    private void addGuiComponents() {
        JLabel titleLabel = new JLabel("Morse Code Translator");
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel inputTextLabel = new JLabel("Enter the text: ");
        inputTextLabel.setBounds(140, 20, 200, 20);
        inputTextLabel.setFont(new Font("Helvetica", Font.BOLD, 18));

        inputTextArea = new JTextArea();
        inputTextArea.addKeyListener(this);
        inputTextArea.setFont(new Font("Helvetica", Font.PLAIN, 20));
        inputTextArea.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        inputTextArea.setLineWrap(true);
        inputTextArea.setWrapStyleWord(true);
        inputTextArea.setBounds(17, 60, 375, 295);

        JLabel inputMorseCodeLabel = new JLabel("Morse Code: ");
        inputMorseCodeLabel.setBounds(540, 20, 200, 20);
        inputMorseCodeLabel.setFont(new Font("Helvetica", Font.BOLD, 18));

        morseCodeTextArea = new JTextArea();
        morseCodeTextArea.setFont(new Font("Helvetica", Font.PLAIN, 20));
        morseCodeTextArea.setLineWrap(true);
        morseCodeTextArea.setWrapStyleWord(true);
        morseCodeTextArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10,10));
        morseCodeTextArea.setEditable(false);
        morseCodeTextArea.setBounds(405, 60, 375, 295);

        add(titleLabel);
        add(inputMorseCodeLabel);
        add(inputTextLabel);
        add(inputTextArea);
        add(morseCodeTextArea);

    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {

    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {

    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != KeyEvent.VK_SHIFT) {
                String textInput = inputTextArea.getText();
                morseCodeTextArea.setText(morseCodeController.morseCodeTranslator(textInput));
        }
    }
}
