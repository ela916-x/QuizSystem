package quiz;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TrueFalseQuestionTest {

    @Test
    void trueAnswerIsCorrect() {
        TrueFalseQuestion q =
                new TrueFalseQuestion("test", 10, true);

        boolean result = q.checkAnswer("true");
        System.out.println("trueAnswerIsCorrect sonucu: " + result);

        assertTrue(result);
    }

    @Test
    void falseAnswerIsIncorrect() {
        TrueFalseQuestion q =
                new TrueFalseQuestion("test", 10, true);

        boolean result = q.checkAnswer("false");
        System.out.println("falseAnswerIsIncorrect sonucu: " + result);

        assertFalse(result);
    }

    @Test
    void getCorrectAnswerReturnsTrue() {
        TrueFalseQuestion q =
                new TrueFalseQuestion("test", 10, true);

        String correct = q.getCorrectAnswer();
        System.out.println("getCorrectAnswer sonucu: " + correct);

        assertEquals("true", correct);
    }
}
