package quiz;

/**
 * TrueFalseQuestion sinifi, dogru / yanlis
 * (true / false) tipindeki sorulari temsil eder.
 *
 * Bu sinif;
 * - Sorunun dogru cevabini boolean olarak saklar
 * - Kullanicinin girdigi cevabi kontrol eder
 * - Quiz icinde diger soru tipleriyle
 *   polimorfizm sayesinde ayni sekilde kullanilir
 */
public class TrueFalseQuestion extends Question {

    private boolean correctAnswer;

    /**
     * TrueFalseQuestion icin kurucu metot.
     *
     * @param questionText soru metni
     * @param points soruya ait puan
     * @param correctAnswer dogru cevap (true veya false)
     */
    public TrueFalseQuestion(String questionText, int points, boolean correctAnswer) {
        super(questionText, points);
        this.correctAnswer = correctAnswer;
    }

    /**
     * Kullanicinin verdigi cevabin dogru olup olmadigini kontrol eder.
     *
     * @param answer kullanicinin girdigi cevap
     * @return cevap dogruysa true, degilse false
     */
    @Override
    public boolean checkAnswer(String answer) {
        return Boolean.parseBoolean(answer) == correctAnswer;
    }

    /**
     * Sorunun dogru cevabini String olarak dondurur.
     *
     * @return dogru cevap
     */
    @Override
    public String getCorrectAnswer() {
        return String.valueOf(correctAnswer);
    }
}
