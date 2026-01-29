import java.util.HashMap;

public class PunctuationCounter {
    public static void main(String[] args) {

    String text = "Mary had a little lamb, her fleece was as white as snow, and everywhere Mary went, the lamb was sure to go.\n" +
        "-that was a nice poem-\nthe end.";


    HashMap<Character, Integer> punctuationCounts = new HashMap<>();


    for (int i = 0; i < text.length(); i++) {
    char currentChar = text.charAt(i);


    if (isPunctuation(currentChar)) {
    punctuationCounts.put(currentChar, punctuationCounts.getOrDefault(currentChar, 0) + 1);
}
}


System.out.println("Punctuation      |      Count");
System.out.println("_____________________________");


for (char punctuation : punctuationCounts.keySet()) {
    System.out.println("      " + punctuation + "          |     " + punctuationCounts.get(punctuation));
}
}


public static boolean isPunctuation(char c) {
    return ",.!?-:;()[]{}'\"".indexOf(c) != -1;
}
}
