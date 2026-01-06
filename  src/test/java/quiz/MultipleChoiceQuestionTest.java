package quiz;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MultipleChoiceQuestionTest {

    @Test
    void correctAnswerReturnsTrue() {
        MultipleChoiceQuestion q =
                new MultipleChoiceQuestion(
                        "test",
                        10,
                        new String[]{"x", "y", "z", "w"},
                        "b"
                );

        boolean result = q.checkAnswer("b");
        System.out.println("correctAnswerReturnsTrue sonucu: " + result);

        assertTrue(result);
    }

    @Test
    void wrongAnswerReturnsFalse() {
        MultipleChoiceQuestion q =
                new MultipleChoiceQuestion(
                        "test",
                        10,
                        new String[]{"x", "y", "z", "w"},
                        "b"
                );

        boolean result = q.checkAnswer("a");
        System.out.println("wrongAnswerReturnsFalse sonucu: " + result);

        assertFalse(result);
    }

    @Test
    void getCorrectAnswerReturnsCorrectValue() {
        MultipleChoiceQuestion q =
                new MultipleChoiceQuestion(
                        "test",
                        10,
                        new String[]{"x", "y", "z", "w"},
                        "c"
                );

        String correct = q.getCorrectAnswer();
        System.out.println("getCorrectAnswer sonucu: " + correct);

        assertEquals("c", correct);
    }
}
