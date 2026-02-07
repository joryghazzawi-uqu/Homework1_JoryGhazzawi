
public class Card {
    
    // Variable to track if the last answer was wrong
    private boolean isIncorrect;
    private String name;

        public Card(boolean isIncorrect, String name) {
        this.isIncorrect = isIncorrect;
        this.name = name;
    }

    // Method to check if the card was answered incorrectly
    public boolean wasAnsweredIncorrectly() {
        return isIncorrect;
    }

    public String getName() {
        return name;
    }
}






