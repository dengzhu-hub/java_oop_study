# Cockpit Java Lab

A Windows + VS Code starter workspace for learning Java, then expanding to Kotlin and Android-related code reading.

## Requirements

- JDK 21
- Apache Maven 3.9+
- Visual Studio Code
- VS Code Extension Pack for Java

Check the environment in a new PowerShell terminal:

```powershell
java -version
javac -version
mvn -version
```

All three commands should work. `mvn -version` should report the JDK it is using.

## Open the project

1. Extract this ZIP to a stable path, for example `D:\\Dev\\Cockpit_Java_VSCode_Starter`.
2. In VS Code, choose **File -> Open Folder** and select the extracted folder.
3. Install the recommended extensions when VS Code prompts you.
4. Wait for Java language server and Maven project import to finish.

## Run

From the VS Code terminal:

```powershell
mvn clean compile
mvn test
mvn package
mvn exec:java -Dexec.mainClass="com.cockpit.learning.App"
```

The final command requires the Maven Exec plugin to be downloaded on first use. Alternatively, open `App.java` and click **Run** above `main`, or press F5 and select **Run Cockpit Java Lab**.

## Project layout

```text
Cockpit_Java_VSCode_Starter/
├─ .vscode/
│  ├─ extensions.json
│  ├─ settings.json
│  ├─ launch.json
│  └─ tasks.json
├─ src/
│  ├─ main/java/com/cockpit/learning/
│  │  ├─ App.java
│  │  └─ CollectionDemo.java
│  └─ test/java/com/cockpit/learning/
│     └─ AppTest.java
├─ pom.xml
└─ README.md
```

## Learning path

1. Java syntax and data types
2. OOP: class, object, encapsulation, inheritance, polymorphism, interface
3. Collections: List, Set, Map, generics, Iterator
4. Exceptions, files, streams and lambdas
5. Kotlin syntax and Java/Kotlin interoperability
6. Android project structure, Gradle, Activity, Service, framework and log analysis

## Notes

- Keep source files under `src/main/java`; tests go under `src/test/java`.
- Do not put project source code inside `target`; Maven regenerates that folder.
- Android projects may require a different JDK depending on their Gradle / Android Gradle Plugin versions. Check the target project's requirements before switching JDK.
