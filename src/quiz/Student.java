package quiz;

/**
 * Student sinifi, quiz sistemine giren ogrencinin
 * temel bilgilerini ve quiz sonunda aldigi puani tutar.
 *
 * Bu sinif;
 * - Ogrenci adini
 * - Ogrenci numarasini
 * - Ogrencinin aldigi puani
 * saklayan bir entity (varlik) sinifidir.
 */
public class Student {

    private String name;
    private String studentNumber;
    private int score;

    /**
     * Student sinifi icin kurucu metot.
     *
     * @param name ogrenci adi
     * @param studentNumber ogrenci numarasi
     */
    public Student(String name, String studentNumber) {
        this.name = name;
        this.studentNumber = studentNumber;
        this.score = 0;
    }

    /**
     * Ogrencinin adini dondurur.
     *
     * @return ogrenci adi
     */
    public String getName() {
        return name;
    }

    /**
     * Ogrencinin numarasini dondurur.
     *
     * @return ogrenci numarasi
     */
    public String getStudentNumber() {
        return studentNumber;
    }

    /**
     * Ogrencinin quiz sonunda aldigi puani dondurur.
     *
     * @return ogrenci puani
     */
    public int getScore() {
        return score;
    }

    /**
     * Ogrencinin aldigi puani ayarlar.
     *
     * @param score ogrencinin aldigi puan
     */
    public void setScore(int score) {
        this.score = score;
    }
}
