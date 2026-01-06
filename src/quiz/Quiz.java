package quiz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**
 * Quiz sinifi, soru listesini yoneten ve
 * kullanicinin verdigi cevaplara gore
 * quiz akisini calistiran siniftir.
 *
 * Bu sinif;
 * - Sorulari saklar
 * - Sorulari karistirir
 * - Kullanicidan cevap alir
 * - Dogru / yanlis cevaplari kontrol eder
 * - Puan hesaplar
 * - Detayli sonuc raporu uretir
 */
public class Quiz implements Gradable {

	/**
	 * Quiz sirasinda sorulabilecek maksimum soru sayisi
	 */
	private static final int MAX_QUESTIONS = 5;


    /**
     * AnswerRecord sinifi, her bir soru icin
     * kullanicinin verdigi cevabi ve
     * cevabin dogru olup olmadigini saklar.
     */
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

    /** Kullanicinin cevapladigi sorulara ait kayitlar */
    private List<AnswerRecord> records = new ArrayList<>();

    /** Quiz icindeki soru listesi */
    private List<Question> questions = new ArrayList<>();

    /** Quiz sonunda hesaplanan toplam puan */
    private int totalScore = 0;

    /** Quiz'e yeni bir soru ekler */
    public void addQuestion(Question q) {
        questions.add(q);
    }

    /** Quiz'i baslatir */
    public void startQuiz() {
        Collections.shuffle(questions);

        Scanner scanner = new Scanner(System.in);
        int maxQuestions = Math.min(MAX_QUESTIONS, questions.size());

        for (int i = 0; i < maxQuestions; i++) {
            Question question = questions.get(i);
            System.out.println(question.getQuestionText());

            String answer;
            while (true) {
                answer = scanner.nextLine().trim().toLowerCase();

                if (question instanceof MultipleChoiceQuestion) {
                    if (answer.equals("a") || answer.equals("b")
                            || answer.equals("c") || answer.equals("d")) {
                        break;
                    }
                } else if (question instanceof TrueFalseQuestion) {
                    if (answer.equals("true") || answer.equals("false")) {
                        break;
                    }
                }
                System.out.println("Gecersiz giris, lutfen uygun bir cevap giriniz:");
            }

            boolean correct = question.checkAnswer(answer);

            if (correct) {
                totalScore += question.getPoints();
            }

            records.add(new AnswerRecord(question, answer, correct));
        }
    }

    /** Toplam puani dondurur */
    @Override
    public int getScore() {
        return totalScore;
    }

    /**
     * Quiz sonunda:
     * - Dogru yapilan sorular
     * - Yanlis yapilan sorular
     * ayri ayri gosterilir
     */
    public void showDetailedResults() {
        System.out.println("\n--- Quiz Ozeti ---");

        System.out.println("\nDogru yapilan sorular:");
        int correctCount = 0;
        for (AnswerRecord r : records) {
            if (r.isCorrect) {
                System.out.println("- " + r.question.getQuestionText().split("\n")[0]);
                correctCount++;
            }
        }
        if (correctCount == 0) {
            System.out.println("Yok");
        }

        System.out.println("\nYanlis yapilan sorular:");
        int wrongCount = 0;
        for (AnswerRecord r : records) {
            if (!r.isCorrect) {
                System.out.println("- " + r.question.getQuestionText().split("\n")[0]);
                wrongCount++;
            }
        }
        if (wrongCount == 0) {
            System.out.println("Yok");
        }
        
    }
    /**
     * Quiz icindeki toplam soru sayisini dondurur.
     *
     * @return soru sayisi
     */
    public int getQuestionCount() {
        return questions.size();
    }

}
