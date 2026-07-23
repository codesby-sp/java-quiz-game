public class QuestionBank {

    public static Question[] getJavaQuestions() {

        return new Question[]{

                new Question(
                        "Which language runs on the JVM?",
                        new String[]{
                                "A. Python",
                                "B. Java",
                                "C. C++",
                                "D. JavaScript"
                        },
                        'B'
                ),

                new Question(
                        "Who developed Java?",
                        new String[]{
                                "A. Microsoft",
                                "B. Google",
                                "C. Sun Microsystems",
                                "D. Apple"
                        },
                        'C'
                )
        };
    }

    public static Question[] getGKQuestions() {

        return new Question[]{

                new Question(
                        "Capital of India?",
                        new String[]{
                                "A. Mumbai",
                                "B. Delhi",
                                "C. Chennai",
                                "D. Kolkata"
                        },
                        'B'
                ),

                new Question(
                        "Largest Ocean?",
                        new String[]{
                                "A. Atlantic",
                                "B. Pacific",
                                "C. Indian",
                                "D. Arctic"
                        },
                        'B'
                )
        };
    }

    public static Question[] getScienceQuestions() {

        return new Question[]{

                new Question(
                        "Water's chemical formula?",
                        new String[]{
                                "A. CO2",
                                "B. O2",
                                "C. H2O",
                                "D. NaCl"
                        },
                        'C'
                ),

                new Question(
                        "Planet known as the Red Planet?",
                        new String[]{
                                "A. Venus",
                                "B. Mars",
                                "C. Jupiter",
                                "D. Saturn"
                        },
                        'B'
                )
        };
    }
}