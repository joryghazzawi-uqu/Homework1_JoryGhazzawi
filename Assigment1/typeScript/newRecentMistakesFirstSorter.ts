// Interface for the Card object
interface Card {
    wasAnsweredIncorrectly(): boolean;
    getName(): string;
}

// Interface for the Card Organizer
interface CardOrganizer {
    organize(cards: Card[]): Card[];
}

// FlashCard class implementation
class FlashCard implements Card {
    private isIncorrect: boolean;
    private name: string;

    constructor(isIncorrect: boolean, name: string) {
        this.isIncorrect = isIncorrect;
        this.name = name;
    }

    wasAnsweredIncorrectly(): boolean {
        return this.isIncorrect;
    }

    getName(): string {
        return this.name;
    }
}

// Sorter implementation putting mistakes first
const newRecentMistakesFirstSorter: CardOrganizer = {
    organize(cards: Card[]): Card[] {
        const mistakes: Card[] = [];
        const correct: Card[] = [];

        // Separate cards while maintaining original order
        for (const card of cards) {
            if (card.wasAnsweredIncorrectly()) {
                mistakes.push(card);
            } else {
                correct.push(card);
            }
        }

        // Merge lists with mistakes at the beginning
        return [...mistakes, ...correct];
    }
};

// Main function to test the logic
function main() {
    const cardList: Card[] = [];

    cardList.push(new FlashCard(false, "Correct 1"));
    cardList.push(new FlashCard(true,  "Mistake 1"));
    cardList.push(new FlashCard(false, "Correct 2"));
    cardList.push(new FlashCard(true,  "Mistake 2"));
    cardList.push(new FlashCard(true,  "Mistake 3"));

    const result = newRecentMistakesFirstSorter.organize(cardList);

    console.log("Sorted Cards Output:");
    for (const c of result) {
        console.log(c.getName());
    }
}

main();
