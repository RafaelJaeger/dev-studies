# Glossary

Domain terms used in dev-studies. Each concept has exactly one name, used
consistently in the Java code, the database and the REST API.

The app UI may stay in Portuguese; code, database, API and documentation
always use the English name from this table.

## Naming conventions

| Layer | Style | Example |
| --- | --- | --- |
| Java classes | PascalCase noun | `StudySession` |
| Java fields and methods | camelCase; methods start with a verb | `dueDate`, `findDueCards` |
| Booleans | read as a question | `isDue`, `hasStarted` |
| Database tables and columns | snake_case, singular | `study_session`, `due_date` |
| API paths | kebab-case, plural | `/api/study-sessions` |

`—` means the concept does not exist in that layer (for example, a value that
is calculated and never stored).

## Terms

### Study content

| Portuguese | Java | Database | API | Definition |
| --- | --- | --- | --- | --- |
| Trilha | `Track` | — | — | The full study plan: the ordered list of all phases. Not stored; built from the phases. |
| Fase | `Phase` | `phase` | — | A stage of the track that groups related topics (for example, "Java" or "PostgreSQL"). |
| Tema | `Topic` | `topic` | `/api/topics` | A subject to study inside a phase, with a guiding question, theory and exercises. |
| Pergunta-guia | `guidingQuestion` (field of `Topic`) | `guiding_question` (column) | — | The question that drives the theory step and must be answered from memory at the end. |
| Anotação | `Note` | `note` | `/api/notes` | The answer written from memory at the end of the theory step. Flashcards are created from it. |
| Exercício | `Exercise` | `exercise` | `/api/exercises` | A multiple-choice question about a topic, corrected right away. |
| Alternativa | `Option` | `exercise_option` | — | One of the possible answers of an exercise. The right one is stored in `Exercise.correctOptionIndex`. |

### Spaced repetition

| Portuguese | Java | Database | API | Definition |
| --- | --- | --- | --- | --- |
| Flashcard | `Flashcard` | `flashcard` | — | A question and answer pair to review with spaced repetition. |
| Caixa | `box` (field of `Flashcard`) | `box` (column) | — | Leitner box (1, 2, 7, 14 or 30 days) that defines the interval until the next review. |
| Próxima revisão | `dueDate` (field of `Flashcard`) | `due_date` (column) | — | The date when a flashcard must be reviewed again. A card is due when `dueDate` is today or earlier. |
| Revisão | `Review` | `review` | `/api/reviews` | One answer given to a flashcard during a review, with its grade and date. |
| Nota da resposta | `Grade` (enum: `AGAIN`, `HARD`, `EASY`) | `grade` (column of `review`) | — | How well a flashcard was remembered. `AGAIN` sends it back to the first box, `HARD` keeps it in the same box and `EASY` moves it to the next box. |
| Fila de revisão | `ReviewQueue` | — | — | The list of flashcards that are due today, in review order. Calculated, not stored. |
| Agendador de revisão | `ReviewScheduler` | — | — | Applies the Leitner rules: given a grade, decides the new box and due date of a flashcard. |

### Daily routine and progress

| Portuguese | Java | Database | API | Definition |
| --- | --- | --- | --- | --- |
| Sessão de estudo | `StudySession` | `study_session` | `/api/study-sessions` | A block of focused work, of study or of project, with start time, duration and a short log. |
| Missão do dia | `DailyMission` | — | `/api/today` | The daily goal: review all due flashcards and complete at least one study session. |
| Sequência de dias | `streak` | — | — | Number of consecutive days the daily mission was completed. Calculated, not stored. |
| Dia trabalhado | `ActivityDay` | `activity_day` | — | A day with at least one commit on GitHub, used in the activity map. |
| Dúvida | `OpenQuestion` | `open_question` | — | A question from work saved to investigate later. |
| Marco | `Milestone` | `milestone` | — | A group of roadmap tasks that delivers one part of the project (for example, "REST API"). |

### Users

| Portuguese | Java | Database | API | Definition |
| --- | --- | --- | --- | --- |
| Usuário | `AppUser` | `app_user` | — | A person who signs in to the app. Not named `user` because it is a reserved word in PostgreSQL. |