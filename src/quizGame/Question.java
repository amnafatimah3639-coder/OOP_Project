package quizGame;

public abstract class Question{

    // Encapsulation : private, so no other class can change them directly.

    private final String text;
    private final int points;


    protected Question( String text,int points){
        if(text ==null || text.isBlank()){
            throw new IllegalArgumentException("quizGame.Question text cannot be empty");

        }
        if (points <=0){
            throw new IllegalArgumentException("points must be greater than 0");

        }
        this.text=text.trim();
        this.points=points;

    }

    public String getText(){

        return text;
    }
    public int getPoints(){
        return points;
    }

    public abstract boolean checkAnswer(String answer);//Each child decides what "correct" means for its own type
    public abstract String display();//Each child decides what "correct" means for its own type (the question plus options if any)
    public abstract String toFileLine();//One line used to save this question in questions.txt.

}

//An abstract class is a class you can't create objects from directly. It exists only to be a parent that other classes inherit from.

