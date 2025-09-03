Rewrite Java method 'MessageUtil.sendMessageToClient' in Kotlin in 2-3 lines
===
Preparations:
1. create the `com.abnamro.workshop.kotlin.ex03.nullability` package in both `src/main/java` and `src/main/kotlin` folders
2. save the `Dependencies.kt` file in the `src/main/kotlin/com/abnamro/workshop/kotlin/ex03/nullability/Dependencies.kt` 
folder which contains the following content:
```kotlin
package com.abnamro.workshop.kotlin.ex02.nullability

class Client(val personalInfo: PersonalInfo?)
class PersonalInfo(val email: String?)

interface Mailer {
    fun sendMessage(email: String, message: String)
}
```
3. save the "source" `MessageUtil.java` file in the `src/main/java/com/abnamro/workshop/kotlin/ex03/nullability/MessageUtil.java` 
folder:
```java
package com.abnamro.workshop.kotlin.ex02.nullability;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MessageUtil {
    public static void sendMessageToClient(@Nullable Client client, @Nullable String message, @NotNull Mailer mailer) {
        if (client == null || message == null) return;

        PersonalInfo personalInfo = client.getPersonalInfo();
        if (personalInfo == null) return;

        String email = personalInfo.getEmail();
        if (email == null) return;

        mailer.sendMessage(email, message);
    }
}
```

Execution:
4. Implement in the `src/main/kotlin/com/abnamro/workshop/kotlin/ex03/nullability/MessageSender.kt` file the 
functionality of `MessageUtil` but in 2 - 3 lines of Kotlin code:
```kotlin
package com.abnamro.workshop.kotlin.ex02.nullability

/*
Rewrite Java method 'MessageUtil.sendMessageToClient' in Kotlin in 2-3 lines.
*/
fun sendMessageToClient(client: Client?, message: String?, mailer: Mailer) {
    TODO()
}
```
