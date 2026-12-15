import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuizApp {

    static class Question {
        private final String prompt;
        private final String[] options;
        private final int correctOption; // 1-based index (1 to 4)

        public Question(String prompt, String[] options, int correctOption) {
            this.prompt = prompt;
            this.options = options;
            this.correctOption = correctOption;
        }

        public boolean isCorrect(int userChoice) {
            return userChoice == correctOption;
        }

        public void display(int questionNumber) {
            System.out.println("\nQuestion " + questionNumber + ": " + prompt);
            for (int i = 0; i < options.length; i++) {
                System.out.println("  " + (i + 1) + ". " + options[i]);
            }
        }
    }

    private static List<Question> buildSampleQuestions() {
        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
            "Which keyword is used to inherit a class in Java?",
            new String[]{"implements", "extends", "inherits", "super"},
            2
        ));

        questions.add(new Question(
            "Which collection class guarantees unique elements and maintains insertion order?",
            new String[]{"ArrayList", "HashSet", "LinkedHashSet", "PriorityQueue"},
            3
        ));

        questions.add(new Question(
            "What is the default value of an uninitialized int instance variable in Java?",
            new String[]{"0", "null", "-1", "undefined"},
            1
        ));

        questions.add(new Question(
            "Which method is the entry point of a standalone Java application?",
            new String[]{"start()", "run()", "main(String[] args)", "init()"},
            3
        ));

        return questions;
    }

    private static int readChoice(Scanner scanner, int min, int max) {
        while (true) {
            System.out.print("Enter your choice (" + min + "-" + max + "): ");
            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                if (choice >= min && choice <= max) {
                    return choice;
                }
            } else {
                scanner.next(); // discard invalid token
            }
            System.out.println("Invalid input. Please enter a number between " + min + " and " + max + ".");
        }
    }

    public static void main(String[] args) {
        List<Question> questions = buildSampleQuestions();
        int score = 0;

        System.out.println("=== Welcome to the Java Quiz ===");

        try (Scanner scanner = new Scanner(System.in)) {
            for (int i = 0; i < questions.size(); i++) {
                Question q = questions.get(i);
                q.display(i + 1);

                int choice = readChoice(scanner, 1, q.options.length);
                if (q.isCorrect(choice)) {
                    System.out.println("Correct!");
                    score++;
                } else {
                    System.out.println("Incorrect. Correct answer: option " + q.correctOption + ".");
                }
            }
        }

        double percentage = questions.isEmpty() ? 0.0 : (score * 100.0) / questions.size();
        System.out.println("\n=== Quiz Complete ===");
        System.out.printf("Final Score: %d / %d (%.1f%%)%n", score, questions.size(), percentage);
    }
}