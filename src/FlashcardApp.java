class Flashcard {
    private String term;
    private String definition;

    public Flashcard(String term, String definition) {
        this.term = term;
        this.definition = definition;

    }
    public String getTerm() {
            return term;
    }
    public String getDefinition() {
            return definition;
    }

}

public class FlashcardApp {
    public static void main(String[] args) {
        System.out.println("Hello World");

    }
}