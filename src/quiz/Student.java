package quiz;

/**
 * Student sinifi, quiz'e giren ogrencinin bilgilerini ve aldigi puani tutar.
 */
public class Student {

    private String name;
    private String studentNumber;
    private int score;

    public Student(String name, String studentNumber) {
        this.name = name;
        this.studentNumber = studentNumber;
        this.score = 0;
    }

    public String getName() {
        return name;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
