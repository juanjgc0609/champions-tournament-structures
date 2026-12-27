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
| `src/test/java` | JUnit tests of the structures and the controller |
| `docs` | Requirements, abstract data types, class diagram and test design |

## Run

Requires JDK 23 or later and Maven.

```bash
mvn test
mvn compile
java -cp target/classes ui.Main
```
