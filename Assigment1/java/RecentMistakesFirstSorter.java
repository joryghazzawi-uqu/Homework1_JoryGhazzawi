
import java.util.ArrayList;
import java.util.List;

/**
 * Sorter that puts recently failed cards at the beginning.
 * This implementation is stable.
 */
public class RecentMistakesFirstSorter implements CardOrganizer {

    @Override
    public List<Card> organize(List<Card> cards) {
        // Create two lists to separate cards
        List<Card> mistakes = new ArrayList<>();
        List<Card> correct = new ArrayList<>();

        // Loop through the cards once (Stability is maintained)
        for (Card card : cards) {
            if (card.wasAnsweredIncorrectly()) {
                mistakes.add(card); // Add to mistakes list
            } else {
                correct.add(card); // Add to correct list
            }
        }

        // Combine both lists: Mistakes first, then Correct ones
        List<Card> result = new ArrayList<>();
        result.addAll(mistakes);
        result.addAll(correct);

        return result;
    }
}