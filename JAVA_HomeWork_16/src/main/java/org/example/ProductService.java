package org.example;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductService {
    //Реалізувати метод отримання всіх продуктів у вигляді списку, категорія яких
    // еквівалентна “Book” та ціна більш ніж 250.
    public static List<Product> getBooksMoreThen250Price (List<Product> products){
        return products.stream()
                .filter(product -> product.getType().equals("Book"))
                .filter(product -> product.getPrice() > 250)
                .collect(Collectors.toList());
    }
    // Реалізувати метод отримання всіх продуктів як списку, категорія яких еквівалентна “Book”
    // і з можливістю застосування знижки. Фінальний список повинен містити продукти з застосованою знижкою 10%.
    public static List<Product> getDiscount10Books(List<Product> products){
        return products.stream()
                .filter(product -> product.getType().equals("Book"))
                .filter(Product::isDiscount)
                .map(product -> new Product(
                        product.getId(),
                        product.getType(),
                        product.getPrice() * 0.9,
                        product.isDiscount(),
                        product.getCreateDate()
                ))
                .collect(Collectors.toList());
    }
    /*Реалізувати метод отримання найдешевшого продукту з категорії “Book”
     У випадку, якщо жоден продукт не знайдено (ситуація, коли немає продукту з категорією),
     викинути виняток з повідомленням “Продукт [категорія: ім'я_категорії] не знайдено”.*/
    public static Product getCheapestBook (List<Product> products) {
        return products.stream()
                .filter(product -> product.getType().equals("Book"))
                .min(Comparator.comparingDouble(Product::getPrice))
                .orElseThrow(() ->new  RuntimeException(
                        "Продукт [категорія: Book] не знайдено"
                ));
    }
    //Реалізувати метод отримання трьох останніх доданих продуктів
    public static List<Product> getLastThreeProducts (List<Product> products) {
        return products.stream()
                .sorted(Comparator.comparing(Product::getCreateDate).reversed())
                .limit(3)
                .collect(Collectors.toList());
    }
    // 5.2 Загальна вартість Book, доданих у поточному році,
    // ціна яких не перевищує 75
    public static double getTotalBooksPriceCurrentYearLess75 (List<Product> products) {
        int currentYear = LocalDate.now().getYear();
        return products.stream()
                .filter(product -> product.getType().equals("Book"))
                .filter(product -> product.getCreateDate().getYear() == currentYear)
                .filter(product -> product.getPrice() <= 75)
                .mapToDouble(Product::getPrice)
                .sum();
    }
    // Реалізувати метод групування об'єктів за типом продукту.
    public static Map<String, List<Product>> groupProductsByType (List<Product> products){
        return products.stream()
                .collect(Collectors.groupingBy(Product::getType));
    }
}

