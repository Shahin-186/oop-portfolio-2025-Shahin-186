import java.util.Scanner;

public class Reverse
{
    public static void main(String[] args)
{
    Scanner scan = new Scanner(System.in);


    System.out.print("Enter a sentence: ");
    String sentence = scan.nextLine();


    String[] words = sentence.split(" ");


    StringBuilder reversedSentence = new StringBuilder();


    for (String word : words)
{

    StringBuilder reversedWord = new StringBuilder(word);
    reversedSentence.append(reversedWord.reverse()).append(" ");
}


System.out.println("Sentence with reversed words: " + reversedSentence.toString().trim());
}
}