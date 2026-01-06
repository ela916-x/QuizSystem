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

        /**
         * AnswerRecord icin kurucu metot.
         *
         * @param question ilgili soru
         * @param userAnswer kullanicinin verdigi cevap
         * @param isCorrect cevabin dogru olup olmadigi
         */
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

    /**
     * Quiz'e yeni bir soru ekler.
     *
     * @param q eklenecek soru
     */
    public void addQuestion(Question q) {
        questions.add(q);
    }

    /**
     * Quiz'i baslatir.
     * Sorular karistirilir ve belirlenen sayida
     * soru kullaniciya sirayla sorulur.
     * Kullanici girdileri kontrol edilir,
     * puanlama yapilir ve sonuc kayit altina alinir.
     */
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

                // Coktan secmeli soru kontrolu
                if (question instanceof MultipleChoiceQuestion) {
                    if (answer.equals("a") || answer.equals("b")
                            || answer.equals("c") || answer.equals("d")) {
                        break;
                    }
                }
                // True / False soru kontrolu
                else if (question instanceof TrueFalseQuestion) {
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

    /**
     * Quiz sonunda elde edilen toplam puani dondurur.
     *
     * @return toplam puan
     */
    @Override
    public int getScore() {
        return totalScore;
    }

    /**
     * Quiz sonunda kullaniciya
     * soru bazli detayli sonuc raporu gosterir.
     * Her soru icin:
     * - Kullanici cevabi
     * - Dogru / yanlis durumu
     * - Gerekirse dogru cevap yazdirilir
     */
    public void showDetailedResults() {
        System.out.println("\n--- Quiz Sonucu ---");
        System.out.println("Cevap Detaylari:");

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
