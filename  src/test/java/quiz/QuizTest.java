package quiz;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuizTest {

    @Test
    void quizStartsWithZeroScore() {
        Quiz quiz = new Quiz();

        int score = quiz.getScore();
        System.out.println("Quiz baslangic puani: " + score);

        assertEquals(0, score);
    }
}
