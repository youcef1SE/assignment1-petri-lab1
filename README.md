# Petri Lab — OOP Java Assignment 1

## 1. What the program does
Petri Lab models a small colony of microbes in a Petri dish. Each microbe has a name, species, energy level, size, generation number, and alive/dead state. Microbes can eat, use energy through metabolism, and divide when their energy is high enough. The dish stores microbes in a fixed-size array and advances the colony one tick at a time.

## 2. Requirements
- Java 17 or newer
- No packages or external libraries

## 3. Compile and run
Run these commands from the project root:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 4. Screenshots
- Main simulation output: `docs/screenshots/main-output.png`
- Automated test output: `docs/screenshots/tests-output.png`

## 5. Design questions (draft answers — review and explain in your own words)
**Why is there no setter for species, energy and generation?**  
Species is `final` because a microbe's species should not change after it is created. Energy is controlled by the allowed behaviors (`eat`, `live`, and `divide`) so it cannot be set to an arbitrary invalid value. Generation is determined by the division process, not manually edited.

**Why does `tick()` save `before`?**  
The tick should process only the microbes that existed when the tick started. A daughter created during the division step must not live or divide in that same tick. Saving the original count makes that rule explicit and prevents new daughters from being processed too early.

**One bug and how it was fixed (example to adapt to your actual experience):**  
A common bug is allowing a newly added daughter to be included in the same tick's processing. I fixed this by storing `int before = count` before the live and divide loops, and using `before` as each loop's limit.

## 6. AI use
OpenAI ChatGPT was used to help interpret the assignment specification, draft and organize the Java implementation, create a set of test cases, and prepare this README and the UML diagram. I reviewed the generated files by compiling and running the project. I will study the implementation and be prepared to explain and modify it during the defense. Keep this disclosure accurate if you make further changes.

## 7. Project structure
```text
assignment1-petri-lab/
├── src/
│   ├── Microbe.java
│   ├── PetriDish.java
│   ├── Main.java
│   └── PetriTests.java
├── docs/
│   ├── classes.png
│   └── screenshots/
├── README.md
└── .gitignore
```

## Before submission
1. Read every class and make sure you can explain each method.
2. Replace the example bug description with a bug you personally encountered, if different.
3. Push this project to a public GitHub repository and submit its URL in Moodle.
4. The assignment requires at least five meaningful commits. The local Git history is included in this archive; push it with the repository if you want to preserve it.
