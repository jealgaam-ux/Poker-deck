public class Main
{
    public static void main (String[] args) {
        Deck deck = new Deck();

        System.out.println(deck.collectionCard.size());

        for (Card c : deck.collectionCard) {
            System.out.println(c);
        }

        deck.shuffle();

        for (Card c : deck.collectionCard) {
            System.out.println(c);
        }

        deck.head();
        deck.pick();
        deck.hand();

    }
}