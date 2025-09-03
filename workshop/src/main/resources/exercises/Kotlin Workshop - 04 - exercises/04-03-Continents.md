Continents
===
Implement a program which reads 2 country names separated by a space from an input stream and prints
a message that those countries are on the same continent or not like `are on the same continent: <result>`. 
Only some countries are supported.

The list of supported countries:

| Country name | Continent     |
|--------------|---------------|
| Germany      | Europe        |
| Mali         | Africa        |
| USA          | North America |
| Canada       | North America |
| Spain        | Europe        |
| Australia    | Australia     |
| Brazil       | South America |
| Kenia        | Africa        |
| India        | Asia          |
| Japan        | Asia          |

For unsupported countries the result should be `false`

Sample Input 1:
```
India Japan
```
Sample Output 1:
```
are on the same continent: true
```
Sample Input 2:
```
Spain Australia
```
Sample Output 2:
```
are on the same continent: false
```
Sample Input 3:
```
Spain2 Unknown
```

Sample Output 3:
```
are on the same continent: false
```

Use `enum`-s in your implementation.



