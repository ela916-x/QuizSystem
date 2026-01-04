package quiz;

public class MultipleChoiceQuestion extends Question {

    private String[] options;
    private String correctAnswer;

    public MultipleChoiceQuestion(String questionText, int points,
                                  String[] options, String correctAnswer) {
        super(questionText, points);
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
/*Özetle Bu Sınıf Ne Yapıyor?

✔ Çoktan seçmeli soru temsil eder
✔ Şıkları tutar
✔ Cevabı kontrol eder
✔ Soruyu düzgün formatta ekrana yazdırır
✔ Polimorfizm ve kalıtımı doğru kullanır*/
    @Override
    public boolean checkAnswer(String answer) {
        return correctAnswer.equalsIgnoreCase(answer);
    }

    @Override
    public String getQuestionText() {
        StringBuilder sb = new StringBuilder();

        // Soru
        sb.append(questionText).append("\n");

        // Şıkları TEK SATIRDA yazdır
        char optionChar = 'a';
        for (int i = 0; i < options.length; i++) {
            sb.append(optionChar)
              .append(") ")
              .append(options[i]);

            // Son şıktan sonra | koyma
            if (i < options.length - 1) {
                sb.append("   ");
            }
            optionChar++;
        }

        return sb.toString();
    }
    @Override
    public String getCorrectAnswer() {
        return correctAnswer;
    }

}
