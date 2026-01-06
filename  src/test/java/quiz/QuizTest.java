package quiz;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuizTest {

    @Test
    void quizStartsWithZeroScore() {
        Quiz quiz = new Quiz();
        assertEquals(0, quiz.getScore());
    }
}
