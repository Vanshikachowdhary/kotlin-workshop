Convert Java Maven project to support both Kotlin and Java and implement "Hello World"
===
1. Visit the Kotlin documentation site (https://kotlinlang.org/docs/home.html)
2. Open the page related to Maven (Tools > Build tools > Maven)
3. Use `org.jetbrains.kotlin:kotlin-bom:2.2.0` for the dependency management
4. Add Kotlin dependencies:
    - `org.jetbrains.kotlin:kotlin-stdlib`
    - `org.jetbrains.kotlin:kotlin-reflect`
5. Add Kotlin Maven plugin to have both Java (in the "src/main/java" folder) and Kotlin (in the `src/main/kotlin` folder)
   sources
    - add the `org.jetbrains.kotlin:kotlin-maven-plugin:2.2.0` plugin
    - add the `maven-compiler-plugin` with required configurations to disable default compile and testCompile executions
6. Enable strict mode for JSR-305 annotations
7. Set `languageVersion` to the `2.2` value
8. Set `jvmTarget` to the `21` value
9. Implement a Kotlin file with the `fun main() { .. }` function which does the following things
    - read a name from the input stream into an immutable variable (val)
    - print a message into a standard output console which contains both `"Hello "` and the name entered
