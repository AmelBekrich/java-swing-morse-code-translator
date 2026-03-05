import java.util.HashMap;

public class MorseCodeController {
    private HashMap<Character, String> morsecodeMap;

    public MorseCodeController() {
        morsecodeMap = new HashMap<>();

        // Uppercase
        morsecodeMap.put('A', ".-");
        morsecodeMap.put('B', "-...");
        morsecodeMap.put('C', "-.-.");
        morsecodeMap.put('D', "-..");
        morsecodeMap.put('E', ".");
        morsecodeMap.put('F', "..-.");
        morsecodeMap.put('G', "--.");
        morsecodeMap.put('H', "....");
        morsecodeMap.put('I', "..");
        morsecodeMap.put('J', ".---");
        morsecodeMap.put('K', "-.-");
        morsecodeMap.put('L', ".-..");
        morsecodeMap.put('M', "--");
        morsecodeMap.put('N', "-.");
        morsecodeMap.put('O', "---");
        morsecodeMap.put('P', ".--.");
        morsecodeMap.put('Q', "--.-");
        morsecodeMap.put('R', ".-.");
        morsecodeMap.put('S', "...");
        morsecodeMap.put('T', "-");
        morsecodeMap.put('U', "..-");
        morsecodeMap.put('V', "...-");
        morsecodeMap.put('W', ".--");
        morsecodeMap.put('X', "-..-");
        morsecodeMap.put('Y', "-.--");
        morsecodeMap.put('Z', "--..");
        morsecodeMap.put(' ', " ");

        // Lowercase
        morsecodeMap.put('a', ".-");
        morsecodeMap.put('b', "-...");
        morsecodeMap.put('c', "-.-.");
        morsecodeMap.put('d', "-..");
        morsecodeMap.put('e', ".");
        morsecodeMap.put('f', "..-.");
        morsecodeMap.put('g', "--.");
        morsecodeMap.put('h', "....");
        morsecodeMap.put('i', "..");
        morsecodeMap.put('j', ".---");
        morsecodeMap.put('k', "-.-");
        morsecodeMap.put('l', ".-..");
        morsecodeMap.put('m', "--");
        morsecodeMap.put('n', "-.");
        morsecodeMap.put('o', "---");
        morsecodeMap.put('p', ".--.");
        morsecodeMap.put('q', "--.-");
        morsecodeMap.put('r', ".-.");
        morsecodeMap.put('s', "...");
        morsecodeMap.put('t', "-");
        morsecodeMap.put('u', "..-");
        morsecodeMap.put('v', "...-");
        morsecodeMap.put('w', ".--");
        morsecodeMap.put('x', "-..-");
        morsecodeMap.put('y', "-.--");
        morsecodeMap.put('z', "--..");
    }

    public String translateToMorseCode(String morseCodeText) {
        StringBuilder translatedText = new StringBuilder();
        for (Character character : morseCodeText.toCharArray()) {
            translatedText.append(morsecodeMap.get(character) + " ");
        }
        return translatedText.toString();
    }
}
