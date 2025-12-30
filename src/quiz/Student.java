package quiz;

/**
 * Student sinifi, quiz'e giren ogrencinin bilgilerini tutar.
 */
public class Student {

    private String name;
    private String studentNumber;
    private int score;

    public Student(String name, String studentNumber) {
        this.name = name;
        this.studentNumber = studentNumber;
    }

    public void takeQuiz(Quiz quiz) {
        quiz.startQuiz();
        this.score = quiz.getScore();
        quiz.showDetailedResults();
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
}
