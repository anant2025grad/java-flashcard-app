import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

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
        Scanner sc = new Scanner(System.in);
        ArrayList<Flashcard> cards = createFlashcards();

        System.out.println("\n---Java Flashcard Tool---");
        System.out.println("---------IST 242---------");

        int numCards = 0;
        while(true) {
            try {
                System.out.println("\nHow many cards would you like to study? (1-50): ");
                numCards = Integer.parseInt(sc.nextLine());

                if(numCards > 0 && numCards <= cards.size()) {
                    break;
                } else {
                    System.out.println("Please enter a number...");
                }
            } catch(NumberFormatException e) {
                System.out.println("Invalid Input. Please Enter a Number.");
            }
        }

        Collections.shuffle(cards);
        List<Flashcard> set = cards.subList(0, numCards);

        int count = 1;
        String msg = "'a' to reveal answer || 'q' to quit";

        for(Flashcard card : set) {
            System.out.println("\nCard #" + count);
            System.out.println("Term: " + card.getTerm());
            System.out.println(msg);

            while(true) {
               String i = sc.nextLine().toLowerCase();
               if(i.equals("a")) {
                   System.out.println("Definition: " + card.getDefinition());
                   break;
               } else if(i.equals("q")) {
                   System.out.println("Thanks for using this study tool! See ya later.");
                   return;
               } else {
                   System.out.println("Invalid input...\n" + msg);
               }
            }

            count++;


        }
        System.out.print("\nYou've completed your study session.");
        System.out.println("\nThanks for using this study tool! See ya later.");
    }

    private static ArrayList<Flashcard> createFlashcards() {
        ArrayList<Flashcard> cards = new ArrayList<>();

        cards.add(new Flashcard("Algorithm", "Step-by-step procedure to solve a problem"));
        cards.add(new Flashcard("Variable", "A container for storing data values"));
        cards.add(new Flashcard("Loop", "Repeats a block of code"));
        cards.add(new Flashcard("ArrayList", "Resizable array in Java"));
        cards.add(new Flashcard("Class", "Blueprint for objects"));
        cards.add(new Flashcard("Object", "Instance of a class"));
        cards.add(new Flashcard("Method", "Function defined in a class"));
        cards.add(new Flashcard("Encapsulation", "Wrapping data and methods together"));
        cards.add(new Flashcard("Inheritance", "Class acquiring properties of another"));
        cards.add(new Flashcard("Polymorphism", "Many forms of a method"));
        cards.add(new Flashcard("Exception", "Error during program execution"));
        cards.add(new Flashcard("Try-Catch", "Handles exceptions"));
        cards.add(new Flashcard("Scanner", "Used for user input"));
        cards.add(new Flashcard("Boolean", "True or false value"));
        cards.add(new Flashcard("String", "Sequence of characters"));
        cards.add(new Flashcard("Integer", "Whole number type"));
        cards.add(new Flashcard("Double", "Decimal number type"));
        cards.add(new Flashcard("For Loop", "Loop with a counter"));
        cards.add(new Flashcard("While Loop", "Loop that runs while condition is true"));
        cards.add(new Flashcard("If Statement", "Conditional logic"));
        cards.add(new Flashcard("Switch", "Multi-condition selection"));
        cards.add(new Flashcard("Constructor", "Initializes object"));
        cards.add(new Flashcard("Getter", "Returns variable value"));
        cards.add(new Flashcard("Setter", "Updates variable value"));
        cards.add(new Flashcard("Static", "Belongs to class, not instance"));
        cards.add(new Flashcard("Final", "Constant value"));
        cards.add(new Flashcard("Break", "Exits loop"));
        cards.add(new Flashcard("Continue", "Skips iteration"));
        cards.add(new Flashcard("Return", "Ends method execution"));
        cards.add(new Flashcard("Package", "Namespace for classes"));
        cards.add(new Flashcard("Import", "Includes other classes"));
        cards.add(new Flashcard("List", "Ordered collection"));
        cards.add(new Flashcard("Index", "Position in list"));
        cards.add(new Flashcard("Compile", "Convert code to bytecode"));
        cards.add(new Flashcard("Run", "Execute program"));
        cards.add(new Flashcard("JVM", "Java Virtual Machine"));
        cards.add(new Flashcard("JDK", "Java Development Kit"));
        cards.add(new Flashcard("IDE", "Integrated Development environment"));
        cards.add(new Flashcard("Debugging", "Fixing code errors"));
        cards.add(new Flashcard("Syntax", "Rules of language"));
        cards.add(new Flashcard("Logic Error", "Incorrect program behavior"));
        cards.add(new Flashcard("Runtime Error", "Error during execution"));
        cards.add(new Flashcard("API", "Prewritten code library"));
        cards.add(new Flashcard("Collection", "Group of objects"));
        cards.add(new Flashcard("HashMap", "Key-value storage"));
        cards.add(new Flashcard("Key", "Identifier in map"));
        cards.add(new Flashcard("Value", "Data in map"));
        cards.add(new Flashcard("Thread", "Path of execution"));
        cards.add(new Flashcard("Recursion", "Method calling itself"));
        cards.add(new Flashcard("Parameter", "Input to method"));

        return cards;
    }
    }
