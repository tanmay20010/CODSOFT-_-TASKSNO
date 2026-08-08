import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class QuizApp {
    static boolean answered = false;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "What is the capital of France? 🇫🇷",
            "Which programming language is this quiz written in? 💻",
            "What is 5 + 7? 🔢"
        };

        String[][] options = {
            {"1. Berlin", "2. Madrid", "3. Paris", "4. Rome"},
            {"1. Python", "2. Java", "3. C++", "4. JavaScript"},
            {"1. 10", "2. 11", "3. 12", "4. 13"}
        };

        int[] correctAnswers = {3, 2, 3};
        int[] userAnswers = new int[questions.length];
        int score = 0;
        int timeLimit = 10;

        System.out.println("🎯 WELCOME TO THE QUIZ GAME! 🎯");

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\n❓ Question " + (i + 1) + ": " + questions[i]);
            for (int j = 0; j < options[i].length; j++) {
                System.out.println("  " + options[i][j]);
            }

            answered = false;
            Timer timer = new Timer();
            TimerTask task = new TimerTask() {
                public void run() {
                    if (!answered) {
                        System.out.println("\n⏰ Time is up!");
                        timer.cancel();
                    }
                }
            };

            timer.schedule(task, timeLimit * 1000);

            System.out.print("👉 Enter your option (1-4) within " + timeLimit + " seconds: ");
            int userChoice = 0;

            if (sc.hasNextInt()) {
                userChoice = sc.nextInt();
                answered = true;
                timer.cancel();
            }

            userAnswers[i] = userChoice;

            if (userChoice == correctAnswers[i]) {
                score++;
            }
        }

        System.out.println("\n📊 --- QUIZ RESULT --- 📊");
        System.out.println("🏆 Your Final Score: " + score + "/" + questions.length);

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\n❓ Question " + (i + 1) + ": " + questions[i]);
            
            if (userAnswers[i] == 0) {
                System.out.println("❌ Your answer: No answer (Time Out)");
            } else if (userAnswers[i] == correctAnswers[i]) {
                System.out.println("✅ Your answer: " + userAnswers[i] + " (Correct!)");
            } else {
                System.out.println("❌ Your answer: " + userAnswers[i] + " (Wrong)");
            }
            
            System.out.println("✔️ Correct answer: " + correctAnswers[i]);
        }

        System.out.println("\n🎉 Thanks for playing! 🎉");
        sc.close();
    }
}
