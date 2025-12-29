package quiz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Quiz implements Gradable {

	private static class AnswerRecord {
	    Question question;
	    String userAnswer;
	    boolean isCorrect;

	    AnswerRecord(Question question, String userAnswer, boolean isCorrect) {
	        this.question = question;
	        this.userAnswer = userAnswer;
	        this.isCorrect = isCorrect;
	    }
	}
	private List<AnswerRecord> records = new ArrayList<>();

    private List<Question> questions = new ArrayList<>();
    private int totalScore = 0;

    public void addQuestion(Question q) {
        questions.add(q);
    }

    public void startQuiz() {
        Collections.shuffle(questions);

        Scanner scanner = new Scanner(System.in);
        int maxQuestions = Math.min(5, questions.size());

        for (int i = 0; i < maxQuestions; i++) {
            Question q = questions.get(i);
            System.out.println(q.getQuestionText());

            String answer;

            while (true) {
                answer = scanner.nextLine().trim().toLowerCase();

                // Çoktan seçmeli soru kontrolü
                if (q instanceof MultipleChoiceQuestion) {
                    if (answer.equals("a") || answer.equals("b")
                            || answer.equals("c") || answer.equals("d")) {
                        break;
                    }
                }
                // True / False soru kontrolü
                else if (q instanceof TrueFalseQuestion) {
                    if (answer.equals("true") || answer.equals("false")) {
                        break;
                    }
                }

                System.out.println("Yanlis girdiniz, lutfen tekrar deneyiniz:");
            }

            boolean correct = q.checkAnswer(answer);

            if (correct) {
                totalScore += q.getPoints();
            }

            records.add(new AnswerRecord(q, answer, correct));

            }
        }
    

    @Override
    public int getScore() {
        return totalScore;
    }
    public void showDetailedResults() {
        System.out.println("\n--- Quiz Sonucu ---");

        int i = 1;
        for (AnswerRecord r : records) {
            System.out.println(i + ") " + r.question.getQuestionText().split("\n")[0]);
            System.out.println("Cevabin: " + r.userAnswer +
                    (r.isCorrect ? " ✅" : " ❌"));

            if (!r.isCorrect) {
                System.out.println("Dogru cevap: " +
                        r.question.getCorrectAnswer());
            }
            System.out.println();
            i++;
        }
    }

}
