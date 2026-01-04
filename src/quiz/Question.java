package quiz;

public abstract class Question {

    protected String questionText;
    protected int points;   // ✅ EKSİK OLAN SATIR BUYDU

    public Question(String questionText, int points) {
        this.questionText = questionText;
        this.points = points;
    }

    public String getQuestionText() {
        return questionText;
    }

    public int getPoints() {
        return points;
    }

    public abstract boolean checkAnswer(String answer);
    public abstract String getCorrectAnswer();

}
/*
 * Bu Sınıf Neyi Sağlıyor?

✔ Kalıtım (Inheritance)
✔ Polimorfizm
✔ Ortak yapı
✔ Temiz ve genişletilebilir tasarım

Yeni bir soru türü eklemek istersen:*/
 