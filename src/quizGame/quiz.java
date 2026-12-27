package quizGame;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

// Owns the array of questions and runs one round of the game. */
public class Quiz {

    // An array has a fixed size, so whenever we delete a question
    // we build a new, smaller array.
    private Question[] questions;

    public Quiz(Question[] questions) {
        this.questions = Arrays.copyOf(questions, questions.length);
    }

    public int size() { return questions.length; }

    public Question[] getQuestions() {
        // Hand out a COPY so nobody can change our array behind our back.
        return Arrays.copyOf(questions, questions.length);
    }

    //DELETE a question. index is 0-based here; Main converts what the user typed.
     // Returns the removed question so the caller can say what was deleted.

    public Question removeQuestion(int index) {
        if (index < 0 || index >= questions.length) {
            throw new IndexOutOfBoundsException("No question at position " + (index + 1));
        }
        Question removed = questions[index];

        // Build a smaller array that skips the removed question.
        Question[] smaller = new Question[questions.length - 1];
        int next = 0;
        for (int i = 0; i < questions.length; i++) {
            if (i != index) {
                smaller[next] = questions[i];
                next++;
            }
        }
        questions = smaller;
        return removed;
    }

    /** One full attempt. */
    public void play(Player player, Scanner in) {
        // Work on a shuffled COPY, so the master array keeps its order.
        Question[] round = Arrays.copyOf(questions, questions.length);
        shuffle(round);

        for (int i = 0; i < round.length; i++) {
            Question q = round[i];
            System.out.println("\nQuestion " + (i + 1) + " of " + round.length
                    + " (" + q.getPoints() + " pts)");
            System.out.println(q.display());
            System.out.print("Your answer: ");
            String answer = in.nextLine();

            player.addPossible(q.getPoints());
            // POLYMORPHISM: we don't care which type q is. Java calls the right checkAnswer().
            if (q.checkAnswer(answer)) {
                player.addScore(q.getPoints());
                System.out.println("Correct! +" + q.getPoints());
            } else {
                System.out.println("Not quite.");
            }
        }
    }

    //  Shuffle by swapping each position with a random earlier position. */
    private static void shuffle(Question[] array) {
        Random random = new Random();
        for (int i = array.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1); // a random number from 0 to i
            Question temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }
}