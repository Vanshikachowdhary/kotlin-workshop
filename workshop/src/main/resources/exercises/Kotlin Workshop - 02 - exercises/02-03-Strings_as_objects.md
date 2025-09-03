Strings as objects
===
Create the `StringsAsObjects.kt` file in the `com.abnamro.workshop.kotlin.ex03` package 
(in the `src/main/kotlin` folder) 

Implement the logic for the following requirements.

You need to decode a string:
* If the string's first symbol is `i`, remove the first symbol. The string will contain a number. 
Add `1` to the number and print it.
* If the string's first symbol is `s`, remove the first symbol. Then print the reversed remainder.
* If otherwise, print the unchanged string.

Here are string functions that you can use:
* `.first()` returns the first symbol of the string.
* `.isEmpty()` returns `true` if the string has no symbols, otherwise, it returns `false`.
* `.drop(n)` removes `n` first symbols from the string and returns the resulting string.
* `.reversed()` returns the reversed string.
* `.toInt()` converts the string to an integer and returns it.

You should output the results using the `println` function.

Sample Input 1:
```
i123
```
Sample Output 1:
```
124
```
Sample Input 2:
```
sabc
```
Sample Output 2:
```
cba
```
Sample Input 3:
```
def
```

Sample Output 3:
```
def
```
Sample Input 4:
```

```

Sample Output 4:
```

```
