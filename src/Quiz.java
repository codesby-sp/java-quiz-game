import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Quiz {

    // Stores all the questions of the quiz
    Question[] questions;

    // Keeps track of the user's score
    int score;

    // Scanner object to take input from the keyboard
    Scanner sc = new Scanner(System.in);

    // Constructor
    // It is called automatically when a Quiz object is created.
    // Here we initialize all the questions and set the score to 0.
    public Quiz() {

        // questions = QuestionBank.getQuestions();

        score = 0;
    }

    private void showWelcome() {

        System.out.println("=================================");
        System.out.println("        JAVA QUIZ GAME");
        System.out.println("=================================");
        System.out.println("Test your knowledge and have fun!");
        System.out.println();
    }

    private void chooseCategory() {

        System.out.println("========== QUIZ GAME ==========");
        System.out.println("1. Java");
        System.out.println("2. General Knowledge");
        System.out.println("3. Science");

        System.out.print("Choose Category: ");

        int choice = sc.nextInt();

        switch (choice) {

            case Category.JAVA:
                questions = QuestionBank.getJavaQuestions();
                break;

            case Category.GENERAL_KNOWLEDGE:
                questions = QuestionBank.getGKQuestions();
                break;

            case Category.SCIENCE:
                questions = QuestionBank.getScienceQuestions();
                break;

            default:
                System.out.println("Invalid Choice.");
                chooseCategory();
        }
    }

    // -----------------------------------------------------
    // Method: startQuiz()
    // Purpose:
    // Displays all the questions one by one,
    // accepts the user's answer,
    // checks whether the answer is correct,
    // updates the score,
    // and finally displays the result.
    // -----------------------------------------------------
    public void startQuiz() {

        showWelcome();

        chooseCategory();

        shuffleQuestions();

        // Loop through every Question object in the questions array
        for (int i = 0; i < questions.length; i++) {

            Question q = questions[i];

            System.out.println("\n------------------------------------");
            System.out.println("Question " + (i + 1) + " of " + questions.length);
            System.out.println("------------------------------------");

            System.out.println(q.question);

            for (String option : q.options) {
                System.out.println(option);
            }

            char answer = getValidAnswer();

            if (answer == q.correctAnswer) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong!");
                System.out.println("Correct Answer: " + q.correctAnswer);
            }
        }

        // Display final score
        System.out.println("\n========== QUIZ FINISHED ==========");
        System.out.println("Your Score: " + score + "/" + questions.length);

        // Calculate percentage
        double percentage = (score * 100.0) / questions.length;

        System.out.printf("Percentage: %.2f%%\n", percentage);

        // Display performance feedback
        if (percentage >= 80) {
            System.out.println("Excellent!");
        }
        else if (percentage >= 60) {
            System.out.println("Good Job!");
        }
        else if (percentage >= 40) {
            System.out.println("Keep Practicing!");
        }
        else {
            System.out.println("Better Luck Next Time!");
        }
    }

    // -----------------------------------------------------
    // Method: getValidAnswer()
    // Purpose:
    // Ensures that the user enters only
    // A, B, C, or D.
    // If the input is invalid,
    // it keeps asking until a valid answer is entered.
    // -----------------------------------------------------
    private char getValidAnswer() {

        while (true) {

            System.out.print("Enter your answer (A/B/C/D): ");

            // Read input and convert it to uppercase
            String input = sc.next().toUpperCase();

            // Check whether only one character was entered
            if (input.length() == 1) {

                char answer = input.charAt(0);

                // Check if the answer is valid
                if (answer == 'A' ||
                    answer == 'B' ||
                    answer == 'C' ||
                    answer == 'D') {

                    return answer;
                }
            }

            // If invalid input, ask again
            System.out.println("Invalid input! Please enter A, B, C, or D.");
        }
    }

    // -----------------------------------------------------
    // Method: playAgain()
    // Purpose:
    // Allows the user to replay the quiz
    // until they choose to exit.
    // -----------------------------------------------------
    public void playAgain() {

        while (true) {

            // Reset score before starting a new quiz
            score = 0;

            // Start the quiz
            startQuiz();

            System.out.print("\nDo you want to play again? (Y/N): ");

            char choice = Character.toUpperCase(sc.next().charAt(0));

            // Exit if the user chooses N
            if (choice == 'N') {

                System.out.println("Thank you for playing!");
                break;
            }
        }
    }

    // -----------------------------------------------------
    // Method: shuffleQuestions()
    // Purpose:
    // Randomizes the order of the questions before each quiz.
    // -----------------------------------------------------
    private void shuffleQuestions() {

        // Convert array into a List
        List<Question> questionList = Arrays.asList(questions);

        // Shuffle the list randomly
        Collections.shuffle(questionList);

        // Convert the shuffled list back into the array
        questions = questionList.toArray(new Question[0]);
    }
}