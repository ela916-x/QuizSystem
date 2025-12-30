package quiz;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TrueFalseQuestionTest {

    @Test
    void trueAnswerIsCorrect() {
        TrueFalseQuestion q =
                new TrueFalseQuestion("test", 10, true);

        assertTrue(q.checkAnswer("true"));
    }

    @Test
    void falseAnswerIsIncorrect() {
        TrueFalseQuestion q =
                new TrueFalseQuestion("test", 10, true);

        assertFalse(q.checkAnswer("false"));
    }

    @Test
    void getCorrectAnswerReturnsTrue() {
        TrueFalseQuestion q =
                new TrueFalseQuestion("test", 10, true);

        assertEquals("true", q.getCorrectAnswer());
    }
}

