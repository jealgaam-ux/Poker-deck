
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Deck
{
        static ArrayList<Card> collectionCard = new ArrayList<Card>();

    public Deck()
    {
           crearDeck();
    }

    public void crearDeck()
    {
        System.out.println("Creando Deck");

        String[] forms = {"Tréboles", "Corazones", "Picas", "Diamantes"};


        for (int i = 0; i < forms.length; i++)
        {
            String color ;
            String palo = forms[i];
            if (palo.equals("Corazones") || palo.equals("Diamantes"))
            {
                color = "Rojo";
            } else
             {
                color = "Negro";
             }
            collectionCard.add(new Card(palo, color, "A"));

            for (int j = 2; j <= 10 ;j++)
            {
                String valor = String.valueOf(j);
                Card carta = new Card(palo, color, valor);
                collectionCard.add(carta);
            }

                collectionCard.add(new Card(palo, color, "J"));
                collectionCard.add(new Card(palo, color, "Q"));
                collectionCard.add(new Card(palo, color, "K"));
        }

    }

    public void shuffle()
    {

        Collections.shuffle(collectionCard);
        System.out.println(" ");
        System.out.println("Se mezclo el Deck");
    }
    public void head()
    {

        Card carta = collectionCard.get(0);
        System.out.println(" ");
        System.out.println(carta);
        collectionCard.remove(0);
        System.out.println("Quedan " + collectionCard.size() + " cartas en el deck");
    }

    public  void pick()
    {
        Random random = new Random();
        int index = random.nextInt(collectionCard.size());
        Card carta = collectionCard.get(index);
        System.out.println(" ");
        System.out.println(carta);
        collectionCard.remove(index);
        System.out.println("Quedan " + collectionCard.size() + " cartas en el deck");
    }
    public Card[] hand ()
    {
        Card[] hand = new Card[5];
        for(int i = 0; i < 5; i++)
        {
            Card carta = collectionCard.get(0);
            hand[i] = carta;
            System.out.println(carta);
            collectionCard.remove(0);
        }
            System.out.println("Quedan " + collectionCard.size() + " cartas en deck");
            return hand;


    }
}
