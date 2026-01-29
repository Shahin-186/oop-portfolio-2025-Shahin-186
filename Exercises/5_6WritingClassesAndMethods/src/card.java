import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Card {
    
      public enum Suit {
        HEARTS, DIAMONDS, CLUBS, SPADES
    }

    public enum FaceValue {
        ACE, TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, TEN, JACK, QUEEN, KING
    }


    Suit suit;
    FaceValue faceValue;


    public Card(Suit suit, FaceValue faceValue) {
        this.suit = suit;
        this.faceValue = faceValue;
    }

   
    public String toString() {
        return faceValue + " of " + suit;
    }
}

class Deck {
    List<Card> cards;

   
    public Deck() {
        cards = new ArrayList<>();
        for (Card.Suit suit : Card.Suit.values()) {
            for (Card.FaceValue faceValue : Card.FaceValue.values()) {
                cards.add(new Card(suit, faceValue));
            }
        }
        Collections.shuffle(cards);
    }


    public Card dealCard() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(0);
    }
}

public class CardDealer {

    public static void main(String[] args) {
        Deck deck = new Deck();  

        System.out.println("Here are 5 random cards: ");
        for (int i = 0; i < 5; i++) {
            Card card = deck.dealCard(); 
            if (card != null) {
                System.out.println(card);  
            }
        }
    }
}
