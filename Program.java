import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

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

public class Program {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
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
        
        

        // Iterate through the questions
        for (Question question : questions) {
            System.out.println(question.getPrompt());
            String userAnswer = scanner.nextLine();
            if (question.checkAnswer(userAnswer)) {
                System.out.println("Correct!");
            } else {
                System.out.println("Incorrect. The correct answer is " + question.getAnswer()); 
            }
            System.out.println();
        }

        scanner.close();
    }
}
