package org.example;

import java.util.Arrays;
import java.util.List;

public class Zad1 {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        List<Integer> numbers = Arrays.asList(15, 8, 23, 4, 42, 16, 11, 30, 7, 19, 2, 35, 28, 13, 6);

        List<Integer> num = numbers.stream()
                    .filter(number -> number % 2 == 0)
                    .sorted().toList();

        System.out.println(num);

    }
}


//## Zadanie 1 - BARDZO ŁATWE (1.5 punkta)
//### Filtrowanie liczb parzystych
//- *Opis:**
//Otrzymujesz listę liczb całkowitych. Używając Stream API, wyfiltruj tylko liczby parzyste, posortuj je rosnąco i zwróć jako listę.
//        - *Dane wejściowe:**
//        ```java
//List<Integer> numbers = Arrays.asList(15, 8, 23, 4, 42, 16, 11, 30, 7, 19, 2, 35, 28, 13, 6);
//        - *Oczekiwany wynik:**

//[2, 4, 6, 8, 16, 28, 30, 42]

//        - *Wymagania:**
//        - Użyj Stream API
//- Zastosuj operację `filter()`
//        - Użyj `sorted()`
//        - Zwróć wynik jako `List<Integer>`