# Champions Tournament Structures

Console application to manage a UEFA Champions League tournament, built on data structures implemented from scratch: hash table, priority queue, queue and stack.

Integrative task 1 of Computación y Estructuras Discretas I, Universidad Icesi, 2025-1.

**Team:** Juan José Gordillo, Jhoan Manuel Tovar, Juan Pablo Martínez.

## Features

- Register teams and matches.
- Undo the last action.
- Create and show the order of matches for the next matchday.
- Show the team rankings.

## Structure

| Path | Contents |
|---|---|
| `src/main/java/structures` | Hash table, priority queue, queue and stack |
| `src/main/java/model` | Teams, matches, actions and controller |
| `src/main/java/ui` | Console menu |
| `src/test/java` | JUnit 5 tests of the structures, the controller and the console |
| `docs` | Requirements, abstract data types, class diagram and test design |

## Run

Requires JDK 17 or later and Maven.

```bash
mvn test                       # 92 JUnit 5 tests
mvn -q compile exec:java       # starts the console menu
```

Without the exec plugin: `mvn compile` and then `java -cp target/classes ui.Main`.

## Behaviour notes

- Undoing a match removes exactly the points that match awarded, so several matches of the same team can be undone in any number of steps.
- Team names are trimmed and cannot be empty; a team cannot play itself and scores cannot be negative.
- The console reads every value as a whole line: a wrong number is asked again, and an error never consumes the next menu option.
