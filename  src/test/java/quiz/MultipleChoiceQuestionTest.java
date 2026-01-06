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

        assertTrue(q.checkAnswer("b"));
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

        assertFalse(q.checkAnswer("a"));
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

        assertEquals("c", q.getCorrectAnswer());
    }

    // 🔹 YENI EKLENEN TEST (commitlik fark)
    @Test
    void checkAnswerShouldBeCaseInsensitive() {
        MultipleChoiceQuestion q =
                new MultipleChoiceQuestion(
                        "test",
                        10,
                        new String[]{"x", "y", "z", "w"},
                        "b"
                );

        assertTrue(q.checkAnswer("B"));
    }
}
