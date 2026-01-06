package quiz;

/**
 * MultipleChoiceQuestion sinifi, coktan secmeli
 * soru tipini temsil eder.
 *
 * Bu sinif;
 * - Soruya ait secenekleri tutar
 * - Dogru cevabi saklar
 * - Kullanicinin verdigi cevabi kontrol eder
 * - Soruyu secenekleriyle birlikte formatli sekilde gosterir
 *
 * Question sinifindan kalitim alir ve
 * polimorfizm sayesinde quiz icinde
 * diger soru tipleriyle ayni sekilde kullanilir.
 */
public class MultipleChoiceQuestion extends Question {

    private String[] options;
    private String correctAnswer;

    /**
     * MultipleChoiceQuestion icin kurucu metot.
     *
     * @param questionText soru metni
     * @param points soruya ait puan
     * @param options coktan secmeli soru secenekleri
     * @param correctAnswer dogru cevabi temsil eden harf
     */
    public MultipleChoiceQuestion(String questionText, int points,
                                  String[] options, String correctAnswer) {
        super(questionText, points);
        this.options = options;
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
        return correctAnswer.equalsIgnoreCase(answer);
    }

    /**
     * Soru metnini ve secenekleri
     * bicimlendirilmis sekilde dondurur.
     *
     * @return soru metni ve secenekler
     */
    @Override
    public String getQuestionText() {
        StringBuilder sb = new StringBuilder();

        // Soru
        sb.append(questionText).append("\n");

        // Secenekler
        char optionChar = 'a';
        for (int i = 0; i < options.length; i++) {
            sb.append(optionChar)
              .append(") ")
              .append(options[i]);

            if (i < options.length - 1) {
                sb.append("   ");
            }
            optionChar++;
        }

        return sb.toString();
    }

    /**
     * Sorunun dogru cevabini dondurur.
     *
     * @return dogru cevap
     */
    @Override
    public String getCorrectAnswer() {
        return correctAnswer;
    }

    /**
     * Verilen cevabin harfini kullanarak
     * secenegin icerigini dondurur.
     *
     * @param answerLetter cevabi temsil eden harf (a, b, c, d)
     * @return secenegin icerigi veya null
     */
    public String getAnswerContent(String answerLetter) {
        int index = answerLetter.toLowerCase().charAt(0) - 'a'; // 'a'->0, 'b'->1...
        if (index >= 0 && index < options.length) {
            return options[index];
        }
        return null;
    }
}