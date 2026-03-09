package com.java;

import java.util.HashMap;

public class MorseCodeController {
    private HashMap<Character, String> morseCodeHashMap;

    public MorseCodeController() {
        morseCodeHashMap = new HashMap<>();

        // Lowercase
        morseCodeHashMap.put('a', ".-");
        morseCodeHashMap.put('b', "-...");
        morseCodeHashMap.put('c', "-.-.");
        morseCodeHashMap.put('d', "-..");
        morseCodeHashMap.put('e', ".");
        morseCodeHashMap.put('f', "..-.");
        morseCodeHashMap.put('g', "--.");
        morseCodeHashMap.put('h', "....");
        morseCodeHashMap.put('i', "..");
        morseCodeHashMap.put('j', ".---");
        morseCodeHashMap.put('k', "-.-");
        morseCodeHashMap.put('l', ".-..");
        morseCodeHashMap.put('m', "--");
        morseCodeHashMap.put('n', "-.");
        morseCodeHashMap.put('o', "---");
        morseCodeHashMap.put('p', ".--.");
        morseCodeHashMap.put('q', "--.-");
        morseCodeHashMap.put('r', ".-.");
        morseCodeHashMap.put('s', "...");
        morseCodeHashMap.put('t', "-");
        morseCodeHashMap.put('u', "..-");
        morseCodeHashMap.put('v', "...-");
        morseCodeHashMap.put('w', ".--");
        morseCodeHashMap.put('x', "-..-");
        morseCodeHashMap.put('y', "-.--");
        morseCodeHashMap.put('z', "--..");

        // Uppercase
        morseCodeHashMap.put('A', ".-");
        morseCodeHashMap.put('B', "-...");
        morseCodeHashMap.put('C', "-.-.");
        morseCodeHashMap.put('D', "-..");
        morseCodeHashMap.put('E', ".");
        morseCodeHashMap.put('F', "..-.");
        morseCodeHashMap.put('G', "--.");
        morseCodeHashMap.put('H', "....");
        morseCodeHashMap.put('I', "..");
        morseCodeHashMap.put('J', ".---");
        morseCodeHashMap.put('K', "-.-");
        morseCodeHashMap.put('L', ".-..");
        morseCodeHashMap.put('M', "--");
        morseCodeHashMap.put('N', "-.");
        morseCodeHashMap.put('O', "---");
        morseCodeHashMap.put('P', ".--.");
        morseCodeHashMap.put('Q', "--.-");
        morseCodeHashMap.put('R', ".-.");
        morseCodeHashMap.put('S', "...");
        morseCodeHashMap.put('T', "-");
        morseCodeHashMap.put('U', "..-");
        morseCodeHashMap.put('V', "...-");
        morseCodeHashMap.put('W', ".--");
        morseCodeHashMap.put('X', "-..-");
        morseCodeHashMap.put('Y', "-.--");
        morseCodeHashMap.put('Z', "--..");

        morseCodeHashMap.put(' ', " / ");
    }

    public String morseCodeTranslator(String text) {
        StringBuilder translatedText = new StringBuilder();
        for (Character c: text.toCharArray()) {
            translatedText.append(morseCodeHashMap.get(c) + " ");
        }
        return  translatedText.toString();
    }
}
