import java.util.*;
import java.io.*;

public class QuizGame {
    private List<Question> questions;
    private int score = 0;
    private Scanner scanner = new Scanner(System.in);

    public QuizGame(List<Question> questions) {
        this.questions = questions;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Quiz Game System =====");
        System.out.println("Select Category:");
        System.out.println("1. Science");
        System.out.println("2. History");
        System.out.println("3. Sports");
        System.out.print("Enter choice: ");

        int choice = -1;

        try {
            choice = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Exiting.");
            return;
        }

        String[] files = {"science.txt", "history.txt", "sports.txt"};

        if (choice < 1 || choice > 3) {
            System.out.println("Invalid choice. Exiting.");
            return;
        }

        QuizLoader loader = new QuizLoader();
        List<Question> questions;

        try {
            questions = loader.loadQuestions(files[choice - 1]);
        } catch (IOException e) {
            System.out.println("Error loading questions: " + e.getMessage());
            return;
        }

        if (questions.isEmpty()) {
            System.out.println("No questions found.");
            return;
        }

        new QuizGame(questions).startQuiz();
    }

    public void startQuiz() {
        for (int i = 0; i < questions.size(); i++) {
            System.out.println("\nQ" + (i + 1) + ":");

            Question q = questions.get(i);
            q.displayQuestion();

            int answer = -1;

            while (answer < 1 || answer > 4) {
                System.out.print("Your answer (1-4): ");
                try {
                    answer = Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Please enter valid input.");
                }
            }

            if (q.checkAnswer(answer)) {
                System.out.println("Correct! ✓");
                score++;
            } else {
                System.out.println("Wrong. Correct answer was option " + q.getCorrectOption());
            }
        }

        showResult();
    }

    private void showResult() {
        System.out.println("\n--- Quiz Complete ---");
        System.out.printf("Final Score: %d / %d%n", score, questions.size());

        double pct = (double) score / questions.size() * 100;
        String grade;

        if (pct >= 90) grade = "A";
        else if (pct >= 75) grade = "B";
        else if (pct >= 60) grade = "C";
        else grade = "D";

        System.out.println("Grade: " + grade);
    }
}