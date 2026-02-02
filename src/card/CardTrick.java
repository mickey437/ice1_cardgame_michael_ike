/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
* Name: Michael Ike Chikamso 
*Student number: 991742013.
*Date modified: jan 29, 2026.
*/
package card;

/**
 * A class that fills a magic hand of 7 cards with random Card Objects
 * and then asks the user to pick a card and searches the array of cards
 * for the match to the user's card. To be used as starting code in ICE 1
 * @author srinivsi
 * 
 */
import java.util.Random;
public class CardTrick {
    
    public static void main(String[] args)
    {
        Card[] magicHand = new Card[7];
        Random rand = new Random();
        
        for (int i=0; i<magicHand.length; i++)
        {
            Card c = new Card();
            int value = rand.nextInt(13)+1;
            int suitIndex = rand.nextInt(4);
            
            //c.setValue(insert call to random number generator here)
            c.setValue(value);
            //c.setSuit(Card.SUITS[insert call to random number between 0-3 here])
            c.setSuit(Card.SUITS[suitIndex]);
            
            magicHand[i] = c;
            
           
        }
        System.out.println("Magic hand:");
        for (Card c : magicHand)
        {
            System.out.println(c);
        }
        
        
        
        Card luckyCard = new Card();
        luckyCard.setValue(2);
        luckyCard.setSuit("Clubs");
     
        boolean found = false;
        for (Card c : magicHand)
        {
            if (c.getValue() == luckyCard.getValue() &&
                c.getSuit().equals(luckyCard.getSuit()))
            {
                found = true;
                break;
            }
        }
        
        if (found)
        {
            System.out.println("yeey! you win, this cards in the magic hands"); 
        }
        else
        {
            System.out.println("ouu, you loose, Try again!!");
        }
        
        
        //insert code to ask the user for Card value and suit, create their card
        // and search magicHand here
        //Then report the result here
        // add one luckcard hard code 2,clubs
    }
    
}
