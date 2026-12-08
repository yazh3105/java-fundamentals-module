# Java Fundamentals

A complete beginner module covering the Java runtime, core syntax, arrays, strings and logic building, with runnable examples for every topic.

## Key Objectives

1. Introduction to Java runtime architecture: JDK, JRE, JVM and the compilation lifecycle.
2. Master Java syntax, variables, operators, input/output, conditional logic and loops.
3. Understand basic array structures, string manipulation and logic-building problems.
4. Set up a local Java development environment (Eclipse, IntelliJ IDEA or VS Code).

## Repository Structure

```
java-fundamentals/
├── README.md
├── SETUP.md                    # Objective 4: install JDK + IDE
├── .gitignore
└── src/
    ├── HelloWorld.java         # Objective 1: first program, runtime info
    ├── VariablesAndTypes.java  # Objective 2: types, casting, constants
    ├── OperatorsDemo.java      # Objective 2: all operator families
    ├── InputOutput.java        # Objective 2: Scanner, printf
    ├── Conditionals.java       # Objective 2: if / switch / ternary
    ├── LoopsDemo.java          # Objective 2: loops, patterns
    ├── ArrayBasics.java        # Objective 3: 1D and 2D arrays
    ├── StringBasics.java       # Objective 3: String and StringBuilder
    ├── LogicBuilding.java      # Objective 3: 15 solved problems
    └── PracticeProblems.java   # Self-check exercises (PASS / FAIL)
```

## 1. Runtime Architecture: JDK, JRE, JVM

| Component | What it is | Contains |
|---|---|---|
| **JVM** (Java Virtual Machine) | Executes bytecode; platform-specific | Class loader, bytecode verifier, interpreter, JIT compiler, garbage collector |
| **JRE** (Java Runtime Environment) | Everything needed to *run* Java programs | JVM + core class libraries |
| **JDK** (Java Development Kit) | Everything needed to *develop* Java programs | JRE + `javac`, `jar`, `jdb`, `javadoc`, `jshell` |

### Compilation lifecycle

```
Hello.java  --javac-->  Hello.class (bytecode)  --JVM-->  machine code  -->  output
 source code             platform-independent             platform-specific
```

1. **Write** source code in a `.java` file.
2. **Compile** with `javac`, which produces platform-independent bytecode in a `.class` file.
3. **Load** the class: the class loader brings bytecode into memory.
4. **Verify** the bytecode for safety.
5. **Execute** with the interpreter and JIT compiler, which turns hot code into native machine code.

Because the bytecode is the same everywhere and each OS has its own JVM, Java is "write once, run anywhere".

## 2. Syntax, Operators, I/O, Conditions and Loops

| Topic | File |
|---|---|
| Primitive types, casting, `final`, `var` | `VariablesAndTypes.java` |
| Arithmetic, relational, logical, bitwise, ternary | `OperatorsDemo.java` |
| `Scanner`, `System.out.printf` | `InputOutput.java` |
| `if`, `else if`, `switch`, switch expressions | `Conditionals.java` |
| `for`, `while`, `do-while`, `break`, `continue`, patterns | `LoopsDemo.java` |

**The 8 primitive types:** `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`.

## 3. Arrays, Strings and Logic Building

- **Arrays** are fixed-size, zero-indexed, and `length` is a field (`arr.length`). See `ArrayBasics.java`.
- **Strings** are immutable; use `StringBuilder` for repeated edits. Compare with `equals()`, never `==`. See `StringBasics.java`.
- **Logic building:** `LogicBuilding.java` has 15 solved problems (reverse, palindrome, vowels, prime, Fibonacci, factorial, second largest, array rotation, Armstrong, GCD/LCM, anagram, frequency, first unique character, two-sum, remove duplicates).
- **Practice:** `PracticeProblems.java` has 8 exercises with self-check output.

## 4. How to Run

Requires JDK 17 or 21 (see [SETUP.md](SETUP.md)).

```bash
cd src

# Compile then run
javac HelloWorld.java
java HelloWorld

# Or run directly from source (Java 11+)
java LoopsDemo.java
```

`InputOutput.java` is interactive: run it and type the values when prompted.

## Suggested Learning Order

`HelloWorld` → `VariablesAndTypes` → `OperatorsDemo` → `InputOutput` → `Conditionals` → `LoopsDemo` → `ArrayBasics` → `StringBasics` → `LogicBuilding` → `PracticeProblems`

## Self-Assessment Checklist

- [ ] I can explain the difference between JDK, JRE and JVM.
- [ ] I can describe what happens between `javac` and program output.
- [ ] I can pick the right primitive type and cast safely.
- [ ] I can read user input with `Scanner` and format output with `printf`.
- [ ] I can write `if`, `switch` and all three loop types without looking.
- [ ] I can traverse, search, reverse and sort an array.
- [ ] I know why `==` fails for Strings and when to use `StringBuilder`.
- [ ] I can solve the `PracticeProblems.java` TODOs from scratch.
