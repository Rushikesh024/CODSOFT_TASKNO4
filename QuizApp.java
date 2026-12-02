import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

class Question {
    String questionText;
    String[] options;
    int correctOptionIndex; // 0-based index (0 = A, 1 = B, 2 = C, 3 = D)

    public Question(String questionText, String[] options, int correctOptionIndex) {
        this.questionText = questionText;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
    }
}

public class QuizApp {
    private static boolean timeUp = false;
    private static int userAnswer = -1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Store Quiz Questions and Options
        List<Question> questions = new ArrayList<>();
        questions.add(new Question(
            "Which keyword is used to inherit a class in Java?",
            new String[]{"1. implements", "2. extends", "3. inherits", "4. super"},
            1 // "2. extends"
        ));
        questions.add(new Question(
            "What is the default value of a boolean variable in Java?",
            new String[]{"1. true", "2. 0", "3. false", "4. null"},
            2 // "3. false"
        ));
        questions.add(new Question(
            "Which data structure uses LIFO (Last-In, First-Out)?",
            new String[]{"1. Queue", "2. ArrayList", "3. LinkedList", "4. Stack"},
            3 // "4. Stack"
        ));

        int score = 0;
        int timeLimitSeconds = 10; // Time limit per question
        List<String> summary = new ArrayList<>();

        System.out.println("=== WELCOME TO THE TIMED QUIZ ===");
        System.out.println("You have " + timeLimitSeconds + " seconds to answer each question.\n");

        // 3. Question Display (One at a time)
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            timeUp = false;
            userAnswer = -1;

            System.out.println("Question " + (i + 1) + ": " + q.questionText);
            for (String option : q.options) {
                System.out.println("  " + option);
            }

            // 2. Timer Implementation
            Timer timer = new Timer();
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    timeUp = true;
                    System.out.println("\n[TIME'S UP!] Press Enter to continue to the next question...");
                }
            }, timeLimitSeconds * 1000L);

            // 4. Answer Submission within given time
            System.out.print("Enter your choice (1-4): ");
            try {
                String input = scanner.nextLine();
                if (!timeUp && !input.trim().isEmpty()) {
                    userAnswer = Integer.parseInt(input.trim()) - 1;
                }
            } catch (NumberFormatException e) {
                userAnswer = -1; // Invalid input treated as wrong
            } finally {
                timer.cancel(); // Stop timer once user submits or moves on
            }

            // 5. Score Calculation & Summary Recording
            if (timeUp) {
                System.out.println("Result: Unanswered (Time expired)\n");
                summary.add("Q" + (i + 1) + ": Incorrect (Time Expired) | Correct: " + q.options[q.correctOptionIndex]);
            } else if (userAnswer == q.correctOptionIndex) {
                score++;
                System.out.println("Result: Correct!\n");
                summary.add("Q" + (i + 1) + ": Correct (" + q.options[q.correctOptionIndex] + ")");
            } else {
                System.out.println("Result: Incorrect! The correct answer was " + q.options[q.correctOptionIndex] + "\n");
                summary.add("Q" + (i + 1) + ": Incorrect | Correct: " + q.options[q.correctOptionIndex]);
            }
        }

        // Result Screen
        System.out.println("=================================");
        System.out.println("           QUIZ RESULTS          ");
        System.out.println("=================================");
        System.out.println("Final Score: " + score + " out of " + questions.size());
        System.out.println("\nSummary:");
        for (String record : summary) {
            System.out.println(" - " + record);
        }
        System.out.println("=================================");

        scanner.close();
    }
}
