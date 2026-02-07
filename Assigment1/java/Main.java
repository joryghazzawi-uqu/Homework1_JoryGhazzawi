
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Card> cardList = new ArrayList<>();
        
        
        cardList.add(new Card(false, "Correct 1")); 
        cardList.add(new Card(true,  "Mistake 1"));  
        cardList.add(new Card(false, "Correct 2")); 
        cardList.add(new Card(true,  "Mistake 2"));  
        cardList.add(new Card(true,  "Mistake 3"));  

        CardOrganizer sorter = new RecentMistakesFirstSorter();
        List<Card> result = sorter.organize(cardList);

        
        System.out.println("Sorted Cards Output:");
        for (Card c : result) {
            System.out.println(c.getName());
        }
    }
}