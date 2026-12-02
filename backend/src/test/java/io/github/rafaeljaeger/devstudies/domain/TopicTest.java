package io.github.rafaeljaeger.devstudies.domain;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TopicTest {

    private static final UUID ID = UUID.randomUUID();
    private static final String TITLE = "Records";
    private static final String GUIDING_QUESTION = "What problem do records solve?";
    private static final String SOURCE = "Effective Java, Item 16";

    @Test
    void shouldCreateTopicWhenAllFieldsAreValid() {
        assertDoesNotThrow(() -> new Topic(ID, Phase.JAVA, TITLE, GUIDING_QUESTION, SOURCE));
    }

    @Test
    void shouldCreateTopicWhenSourceIsNull() {
        assertDoesNotThrow(() -> new Topic(ID, Phase.JAVA, TITLE, GUIDING_QUESTION, null));
    }

    @Test
    void shouldRejectTopicWhenIdIsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Topic(null, Phase.JAVA, TITLE, GUIDING_QUESTION, SOURCE));
    }

    @Test
    void shouldRejectTopicWhenPhaseIsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Topic(ID, null, TITLE, GUIDING_QUESTION, SOURCE));
    }

    @Test
    void shouldRejectTopicWhenTitleIsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Topic(ID, Phase.JAVA, null, GUIDING_QUESTION, SOURCE));
    }

    @Test
    void shouldRejectTopicWhenTitleIsBlank() {
        assertThrows(IllegalArgumentException.class,
                () -> new Topic(ID, Phase.JAVA, "   ", GUIDING_QUESTION, SOURCE));
    }

    @Test
    void shouldRejectTopicWhenGuidingQuestionIsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Topic(ID, Phase.JAVA, TITLE, null, SOURCE));
    }

    @Test
    void shouldRejectTopicWhenGuidingQuestionIsBlank() {
        assertThrows(IllegalArgumentException.class,
                () -> new Topic(ID, Phase.JAVA, TITLE, "   ", SOURCE));
    }
}