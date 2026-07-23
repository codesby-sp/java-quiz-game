public class Question {

    // Stores the question
    String question;

    // Stores the four options
    String[] options;

    // Stores the correct answer
    char correctAnswer;

    // Constructor
    // Initializes a Question object
    public Question(String question, String[] options, char correctAnswer) {

        this.question = question;
        this.options = options;

        // Converts answer to uppercase
        this.correctAnswer = Character.toUpperCase(correctAnswer);
    }
}