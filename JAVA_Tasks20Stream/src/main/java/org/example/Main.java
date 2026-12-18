package org.example;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.List;

import static java.util.Map.Entry.comparingByValue;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
   //1) Фільтрація та сортування
        List<String> words = List.of("Stream", "sapa", "java", "Level", "mid", "MICROservice", "");
   List<String> result = words.stream()
           .filter(s -> s != null && s.length() >= 3)
           .map(s -> s.toLowerCase(Locale.ROOT))
           .sorted(Comparator.comparingInt(String::length)
                   .thenComparing(Comparator.naturalOrder()))
           .toList();
        System.out.println(words);
        System.out.println(result);
        //2) Групування за першою літерою
        List<String> names = List.of("Alice","adam","Bob","brian","АЛЛА");

        Map<String, List<String>> groupByFirstLetter = names.stream()
                .filter(name -> name != null && !name.isEmpty() )
                .collect(Collectors.groupingBy(
                  name -> Character.toString(Character.toUpperCase(name.codePointAt(0))),
                     Collectors.collectingAndThen(
                             Collectors.toList(),
                             list -> {
                                 list.sort(Comparator.naturalOrder());
                                 return list;
                             }
                     )
                ));
        System.out.println(groupByFirstLetter);
        //3) Частоти слів у тексті
        String text = "Java is great. Java is powerful, and Java is popular!";

        Map<String, Long> frequency = Pattern.compile("[\\p{L}\\p{N}]+")
                .matcher(text.toLowerCase(Locale.ROOT))
                .results()
                .map(MatchResult::group)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        System.out.println(frequency);
       // 4. Топ-10 найчастіших слів

   List<Map.Entry<String, Long>> top10 = frequency.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue()
                        .reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
           .limit(10)
           .toList();
   top10.forEach(System.out::println);
//5. Розплющення вкладених колекцій
        List<List<Integer>>matrix = List.of(
                List.of(1, 2, 3),
                List.of(3, 4, 5),
                List.of(5, 6, 7)
        );
        List<Integer> result_2 = matrix.stream()
                .flatMap(List::stream)
                .distinct()
                .sorted()
                .toList();
        System.out.println(result_2);
        //Задача 6. Сортування за спаданням
        List<Integer> sort = List.of(5, 2, 9, 1, 7);
        List<Integer> sortResult = sort.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println(sortResult);
        //Задача 7. Перші три
        List<Integer> firstThree = List.of(8, 3, 10, 1, 6, 4);
        List<Integer> firstThreeResult = firstThree.stream()
                .sorted()
                .limit(3)
                .toList();
        System.out.println(firstThreeResult);
        //Задача 8. Пагінація
List<Integer> pagination = java.util.stream.IntStream.rangeClosed(1,20)
        .boxed()
        .toList();
List<Integer> pageResult = Pagination.pagination(pagination, 3, 5);
        System.out.println(pageResult);
    }

    //Задача 8. Пагінація
    public class Pagination{
      public static <T> List<T> pagination(List<T> list, int pageNumber, int pageSize){
        if (pageNumber < 1 || pageSize <  1){
            throw new IllegalArgumentException( "Номер сторінки та розмір сторінки " +
                    "повинні бути більшими за 0");
        }
        return list.stream()
                .skip((long) (pageNumber - 1) * pageSize)
                .limit(pageSize)
                .toList();
        }
        //Задача 9. Імена студентів
        

    }

    record Employee(String dept, String grade, double salary) {}
    record OrderItem(double price, int quantity) {}
    record Order(long userId, List<OrderItem> items, LocalDateTime createdAt) {}
    record UserOrderDto(long userId, double totalAmount, long totalOrders, LocalDateTime lastOrderAt) {}
    record User(long id, String name, LocalDateTime updatedAt) {}
    record Pair<A, B>(A first, B second) {}
    record CsvRow(String raw, String name, String email, Integer age, boolean valid) {}
}