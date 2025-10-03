import java.util.*;

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Create quiz questions
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("Which language is used for Android development?",
                new String[]{"1. Java", "2. Python", "3. C#", "4. Kotlin"}, 0));

        questions.add(new Question("What does HTML stand for?",
                new String[]{"1. Hyper Trainer Marking Language", "2. Hyper Text Markup Language",
                        "3. Hyper Text Marketing Language", "4. HighText Machine Language"}, 1));

        questions.add(new Question("Which company developed Java?",
                new String[]{"1. Microsoft", "2. Sun Microsystems", "3. Apple", "4. Google"}, 1));

        questions.add(new Question("What is the extension of Java bytecode files?",
                new String[]{"1. .java", "2. .class", "3. .exe", "4. .jar"}, 1));

        // Step 2: Quiz logic
        int score = 0;
        System.out.println("===== Welcome to the Online Quiz App =====\n");

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println((i + 1) + ". " + q.getQuestionText());
            for (String opt : q.getOptions()) {
                System.out.println(opt);
            }

            System.out.print("Your answer (1-4): ");
            int answer = sc.nextInt() - 1; // user enters 1-4, we store as 0-based

            if (answer == q.getCorrectAnswer()) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer is: " + (q.getCorrectAnswer() + 1) + "\n");
            }
        }

        // Step 3: Show final score
        System.out.println("===== Quiz Finished! =====");
        System.out.println("Your Score: " + score + "/" + questions.size());

        sc.close();
    }
}