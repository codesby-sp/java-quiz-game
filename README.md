# 🎯 Quiz Game in Java

An interactive **console-based Quiz Game** developed in **Java** as part of the **Pinnacle Labs Java Development Internship**.

The application allows users to choose a quiz category, answer multiple-choice questions, receive instant feedback, and view their final score, percentage, grade, and performance.

---

## 📌 Features

- 🎮 Interactive console-based quiz
- 📚 Multiple quiz categories
  - Java
  - General Knowledge
  - Science
- 🔀 Randomized question order
- ✅ Multiple-choice questions (A/B/C/D)
- ✔️ Input validation for user answers
- 🏆 Automatic score calculation
- 📊 Percentage calculation
- 📝 Grade calculation
- 💬 Performance feedback
- 🔁 Play Again option
- 🧩 Object-Oriented Programming (OOP) implementation

---

## 🛠️ Technologies Used

- Java
- VS Code
- Java Collections Framework
- Scanner Class

---

## 📂 Project Structure

```text
QUIZ-GAME/
│
├── src/
│   ├── Main.java
│   ├── Quiz.java
│   ├── Question.java
│   ├── QuestionBank.java
│   └── Category.java
│
├── README.md
└── .gitignore
```

---

## 🚀 How to Run

### 1. Clone the repository

```bash
git clone https://github.com/codesby-sp/java-quiz-game.git
```

### 2. Open the project in VS Code

### 3. Navigate to the source folder

```bash
cd src
```

### 4. Compile the Java files

```bash
javac *.java
```

### 5. Run the application

```bash
java Main
```

---

## 🖥️ Sample Output

```text
=================================
        JAVA QUIZ GAME
=================================

Choose a Category

1. Java
2. General Knowledge
3. Science

Enter Choice: 1

--------------------------------
Question 1 of 3
--------------------------------

Which language runs on the JVM?

A. Python
B. Java
C. C++
D. JavaScript

Enter your answer (A/B/C/D): B

Correct!

=================================
QUIZ FINISHED
=================================

Score      : 3/3
Percentage : 100.00%
Grade      : A

Excellent!

1. Play Again
2. Exit
```

---

## 📖 Concepts Used

- Object-Oriented Programming (OOP)
- Classes and Objects
- Constructors
- Arrays
- Methods
- Loops
- Conditional Statements
- Scanner Class
- Java Collections (`Collections.shuffle()`)
- Input Validation
- Switch Statements

---

## 🔮 Future Enhancements

- Add more questions for each category
- Add difficulty levels (Easy, Medium, Hard)
- Add a timer for each question
- Store high scores in a file
- Develop a GUI version using Java Swing or JavaFX
- Connect to a database for question management

---

## 👨‍💻 Author

**Subham Patro**

Developed as part of the **Pinnacle Labs Java Development Internship**.

---