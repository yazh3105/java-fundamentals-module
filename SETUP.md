# Development Environment Setup

## Step 1: Install a JDK (17 or 21 LTS)

Any of these distributions works: Eclipse Temurin (adoptium.net), Oracle JDK, Microsoft Build of OpenJDK, Amazon Corretto.

**Windows:** download the `.msi` installer and tick "Set JAVA_HOME" and "Add to PATH" during setup.

**macOS (Homebrew):**
```bash
brew install --cask temurin@21
```

**Linux (Debian/Ubuntu):**
```bash
sudo apt update
sudo apt install openjdk-21-jdk
```

## Step 2: Verify the installation

```bash
java -version
javac -version
```

Both must print a version. If `javac` is missing, you installed only a JRE; install the full JDK.

If the commands are not found, add the JDK `bin` folder to `PATH` and set `JAVA_HOME`:

```bash
# Linux/macOS (add to ~/.bashrc or ~/.zshrc)
export JAVA_HOME=/path/to/jdk
export PATH="$JAVA_HOME/bin:$PATH"
```
On Windows: System Properties → Environment Variables → add `JAVA_HOME` and append `%JAVA_HOME%\bin` to `Path`.

## Step 3: Choose an IDE

| IDE | Best for | Notes |
|---|---|---|
| **IntelliJ IDEA Community** | Best overall experience | Free; strong refactoring and code completion |
| **Eclipse** | Common in college labs | Free; many tutorials assume it |
| **VS Code** | Lightweight, multi-language | Install the *Extension Pack for Java* |

### IntelliJ IDEA
1. Install from jetbrains.com/idea (Community edition).
2. **New Project** → Language: Java → Build system: IntelliJ → choose your JDK → Create.
3. Right-click `src` → **New → Java Class** → name it `Main`.
4. Click the green ▶ beside `main` to run.

### Eclipse
1. Install "Eclipse IDE for Java Developers".
2. **File → New → Java Project** → pick your JDK → Finish.
3. Right-click `src` → **New → Class**, tick `public static void main(String[] args)`.
4. **Run → Run As → Java Application**.

### VS Code
1. Install VS Code and the **Extension Pack for Java** (Microsoft).
2. Open the `Command Palette` → **Java: Create Java Project** → No build tools.
3. Open a `.java` file and click **Run** above `main`.

## Step 4: Run this repository

Open the `src` folder as your project (or `java-fundamentals` in VS Code), then run `HelloWorld.java`. You should see:

```
Hello, Java!
Java version : <your version>
```

## Troubleshooting

| Problem | Fix |
|---|---|
| `'javac' is not recognized` | JDK `bin` is not on `PATH`; see Step 2 |
| `class X is public, should be declared in a file named X.java` | File name must match the public class name exactly |
| `Could not find or load main class` | Run `java X` from the folder containing `X.class`, without the `.class` extension |
| IDE says "No JDK" | Point the IDE's project SDK to your installed JDK folder |
