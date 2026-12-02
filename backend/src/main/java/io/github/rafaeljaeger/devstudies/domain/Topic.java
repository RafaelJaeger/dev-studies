package io.github.rafaeljaeger.devstudies.domain;

import java.util.UUID;

public record Topic(
        UUID id,
        Phase phase,
        String title,
        String guidingQuestion,
        String source
) {
    public Topic {
        if (id == null) {
            throw new IllegalArgumentException("id must not be null");
        }
        if (phase == null) {
            throw new IllegalArgumentException("phase must not be null");
        }
        if (title == null) {
            throw new IllegalArgumentException("title must not be null");
        }
        if (title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }
        if (guidingQuestion == null) {
            throw new IllegalArgumentException("guidingQuestion must not be null");
        }
        if (guidingQuestion.isBlank()) {
            throw new IllegalArgumentException("guidingQuestion must not be blank");
        }
    }
}
