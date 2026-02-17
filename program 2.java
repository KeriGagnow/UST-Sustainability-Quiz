import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

class Question {
    private String prompt;
    private String answer;

    public Question(String prompt, String answer) {
        this.prompt = prompt;
        this.answer = answer;
    }

    public String getPrompt() {
        return prompt;
    }

    public String getAnswer() {
        return answer;
    }

    public boolean checkAnswer(String userAnswer) {
        return userAnswer.equalsIgnoreCase(answer);
    }
}

public class program{
    private static int score = 0;
    private static String playerName;
    private static long startTime;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        playerName = scanner.nextLine();

        List<Question> questions = new ArrayList<>();

        // Add questions to the list
        questions.add(new Question("Question: Which of the following is true about the Student Sustainability Leadership Program (SSLP)?\n" +
                "A. It is a student employment opportunity designed to prepare the next generation of environmental leaders.\n" +
                "B. It provides hands-on experience with sustainability on campus.\n" +
                "C. It increases student sustainability knowledge and action through peer-education.\n" +
                "D. All of the above.\n" +
                "Enter your answer (A/B/C/D): ", "D"));

        questions.add(new Question("Statement: The Student Sustainability Leadership Program (SSLP) is only for students with environmental majors.\n" +
                "Enter True or False: ", "False"));

        // Record start time
        startTime = System.currentTimeMillis();

        // Set up timer
        Timer timer = new Timer();
        TimerTask timerTask = new TimerTask() {
            @Override
            public void run() {
                System.out.println("Time's up!");
                displayScore();
                System.exit(0);
            }
        };
        int timeLimitInSeconds = 60; // Set time limit
        timer.schedule(timerTask, timeLimitInSeconds * 1000);

        // Iterate through the questions
        for (Question question : questions) {
            System.out.println(question.getPrompt());
            String userAnswer = scanner.nextLine();
            if (question.checkAnswer(userAnswer)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Incorrect. The correct answer is " + question.getAnswer());
            }
            System.out.println();
        }

        // Cancel the timer as the user has completed all questions
        timer.cancel();

        // Record end time
        long endTime = System.currentTimeMillis();

        // Display the final score and time taken
        displayScore();
        displayTimeTaken(startTime, endTime);

        scanner.close();
    }

    private static void displayScore() {
        System.out.println("Quiz completed! " + playerName + "'s final score: " + score + " out of 2");
    }

    private static void displayTimeTaken(long startTime, long endTime) {
        long timeTakenSeconds = (endTime - startTime) / 1000;
        System.out.println("Time taken to complete the quiz: " + timeTakenSeconds + " seconds");
    }
}

