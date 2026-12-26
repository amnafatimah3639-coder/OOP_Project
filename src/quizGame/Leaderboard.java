package quizGame;
import java.util.ArrayList;
import java.util.Comparator;  // it's used for comparing two objects so that Java knows how to sort them.
import java.util.List; //it is an ordered collection of items, like a resizable array

public class Leaderboard {

    private final List <Player> entries;

    public Leaderboard(List<Player> existing){  //It takes one input i.e. a list of players, called existing. In the game , these are the past scores loaded from scores.txt
        this.entries= new ArrayList<>(existing); // It creates a new Arraylist containing a copy of everything in "Existing " and it stores it in the leaderboard's own fiels " entries" .


    }

}
