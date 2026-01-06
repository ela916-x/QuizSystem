 package quiz;

/**
 * Question sinifi, quiz sistemindeki tum soru tipleri icin
 * ortak yapinin tanimlandigi soyut (abstract) siniftir.
 *
 * Bu sinif;
 * - Soru metnini
 * - Soru puanini
 * tutar ve
 * - cevap kontrolu icin soyut metotlar tanimlar.
 *
 * MultipleChoiceQuestion ve TrueFalseQuestion siniflari
 * bu siniftan kalitim alir.
 */
public abstract class Question {

    protected String questionText;
    protected int points;

    /**
     * Question sinifi icin kurucu metot.
     *
     * @param questionText Soru metni
     * @param points Soruya ait puan
     */
    public Question(String questionText, int points) {
        this.questionText = questionText;
        this.points = points;
    }

    /**
     * Soru metnini dondurur.
     *
     * @return soru metni
     */
    public String getQuestionText() {
        return questionText;
    }

    /**
     * Sorunun puan degerini dondurur.
     *
     * @return soru puani
     */
    public int getPoints() {
        return points;
    }

    /**
     * Kullanicinin verdigi cevabin dogru olup olmadigini kontrol eder.
     * Bu metot alt siniflarda override edilir.
     *
     * @param answer kullanici cevabi
     * @return cevap dogruysa true, degilse false
     */
    public abstract boolean checkAnswer(String answer);

    /**
     * Sorunun dogru cevabini dondurur.
     *
     * @return dogru cevap
     */
    public abstract String getCorrectAnswer();
}

/*
 * Bu Sınıf Neyi Sağlıyor?

✔ Kalıtım (Inheritance)
✔ Polimorfizm
✔ Ortak yapı
✔ Temiz ve genişletilebilir tasarım

Yeni bir soru türü eklemek istersen:*/
 