# Quiz Game Engine

A console-based quiz game written in Java. It loads questions from a text file, lets players take a shuffled quiz, tracks scores on a leaderboard, and saves everything to disk. The project is built to demonstrate core object-oriented programming concepts.

## Features

- Three question types: **multiple choice**, **true/false** and **short answer**
- Questions loaded from `questions.txt` (bad lines are skipped with a warning instead of crashing the game)
- Questions are shuffled on every play-through
- Each question has its own point value
- Persistent **leaderboard** saved to `scores.txt`, sorted by score and then percentage
- View and **delete** questions from inside the program (changes are saved back to the file)
- Forgiving input handling: typos in menus or answers never crash the program

## Project Structure

| File | Purpose |
| --- | --- |
| `Main.java` | The menu and user interaction. Hands real work to other classes |
| `Question.java` | Abstract base class for all questions (text, points, shared validation) |
| `MCQQuestion.java` | Multiple-choice question |
| `TrueFalseQuestion.java` | True/false question |
| `ShortAnswerQuestion.java` | Typed answer with several accepted spellings |
| `Quiz.java` | Holds the question list and runs one round of the game |
| `Player.java` | A player and the result of their attempt |
| `Leaderboard.java` | Stores and displays attempts, best first |
| `FileHandler.java` | All file reading and writing (questions and scores) |
| `InvalidQuestionException.java` | Custom exception for malformed lines in `questions.txt` |
| `questions.txt` | The question bank |

## OOP Concepts Used

- **Abstraction:** `Question` is abstract, so you can't create a generic question. Each child must define `checkAnswer()`, `display()` and `toFileLine()`.
- **Inheritance:** the three question types extend `Question` and reuse its text, points and validation.
- **Polymorphism:** `Quiz` works with a `List<Question>` and calls `checkAnswer()` without caring which type each question is.
- **Encapsulation:** fields are private, and `Quiz` returns a read-only view of its question list.
- **Custom exceptions:** `InvalidQuestionException` reports broken lines in the question file.
- **Separation of concerns:** UI in `Main`, game logic in `Quiz`, file access in `FileHandler`.

## Requirements

- Java 14 or newer (the code uses `switch` arrow syntax and `String.isBlank()`)
- Any IDE such as IntelliJ IDEA, or just the command line

## How to Run

### In IntelliJ IDEA

1. Open the project and make sure all `.java` files are in the `src` folder.
2. Put `questions.txt` in the **project root folder** (not inside `src`).
3. Open `Main.java` and click the green **Run** button next to `main`.

### From the command line

Run these from the folder that contains the `.java` files and `questions.txt`:

```bash
javac *.java
java Main
```

## How to Play

When the program starts you will see this menu:

```
1) Play  2) Leaderboard  3) View questions  4) Delete a question  5) Exit
```

| Question type | How to answer |
| --- | --- |
| Multiple choice | Type the number of the option, for example `2` |
| True/false | Type `T` or `F` (or `true` / `false`) |
| Short answer | Type the word or phrase. Capital letters and extra spaces are ignored |

After the last question you see your score and percentage, and the result is saved to the leaderboard.

## Adding Your Own Questions

Open `questions.txt` and add one question per line. Fields are separated by `|`. Lines starting with `#` are comments.

```
MCQ|question text|points|option1;option2;option3;option4|correct option number
TF|question text|points|true or false
SA|question text|points|accepted answer 1;accepted answer 2
```

Examples:

```
MCQ|Which keyword is used to inherit from a class in Java?|10|extends;implements;inherits;super|1
TF|An abstract class can be instantiated directly.|5|false
SA|What keyword creates a new object in Java?|10|new
```



