# Contributing to dev-studies

dev-studies is a personal study project and is not accepting external contributions at the moment.
This guide describes how the project is set up and the conventions it follows.

## Prerequisites

- Java 21
- Node.js (LTS)
- Docker with Docker Compose

## Running locally

Instructions will be added as `backend/` and `frontend/` are set up.

## Branching

`main` is always stable. Never commit directly to it; every change goes through a pull request.

Name branches as `type/short-description`, in kebab-case, using the same types as commit messages:

- `feat/review-scheduler`
- `fix/streak-reset`
- `docs/contributing-guide`
- `chore/docker-compose`

Keep branches small: one roadmap task, one branch, one pull request.

## Commit messages

This project follows [Conventional Commits](https://www.conventionalcommits.org/):

```
type(scope): description
```

- Use lowercase and the imperative mood (`add`, `fix`, `remove`).
- Do not end with a period.
- Keep the first line under 72 characters.
- Use the body to explain why the change was made, when it is not obvious.

Common types:

| Type | Use for |
| --- | --- |
| `feat` | A new feature |
| `fix` | A bug fix |
| `docs` | Documentation only |
| `test` | Adding or updating tests |
| `refactor` | Code changes that neither fix a bug nor add a feature |
| `chore` | Build, tooling, dependencies and configuration |
| `ci` | CI workflows |

Examples:

```
feat(domain): add review scheduler
fix(api): return 404 when topic is not found
docs: add contributing guide
```

## Naming conventions

All code, names and repository documentation are written in English. Do not mix languages and do not use abbreviations.

- **Classes** are nouns: `ReviewScheduler`.
- **Methods** start with a verb: `findDueCards`, `markAsCompleted`.
- **Booleans** read as questions: `isDue`, `hasStarted`, `canSkip`.
- **Collections** are plural: `topics`. **Maps** name their key: `cardsByTopicId`.
- **Database** tables and columns use singular snake_case: `study_session`. Use `app_user` instead of the reserved word `user`.
- **API** paths use plural kebab-case: `/api/study-sessions`.

Domain terms are listed in the [glossary](docs/glossary.md).

## Pull requests

1. Update your local `main` and create a branch from it.
2. Commit your changes following the commit message convention.
3. Open a pull request to `main` with a title in the Conventional Commits format. The title becomes the commit message after the squash merge.
4. Check that:
   - the build and tests pass;
   - the documentation is updated, if needed.
5. Merge with **squash and merge**. The branch is deleted automatically after the merge.