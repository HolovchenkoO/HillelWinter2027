package org.example;

import java.time.LocalDate;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Product> products = List.of(
                new Product(1, "Book", 300, true,
                        LocalDate.of(2024, 1, 10)),

                new Product(2, "Book", 100, true,
                        LocalDate.of(2026, 2, 15)),

                new Product(3, "Book", 50, false,
                        LocalDate.of(2025, 3, 20)),

                new Product(4, "Toy", 100, true,
                        LocalDate.of(2026, 4, 5)),

                new Product(5, "Book", 70, true,
                        LocalDate.of(2026, 5, 10)),

                new Product(6, "Toy", 260, false,
                        LocalDate.of(2025, 12, 10)),

                new Product(7, "Book", 50, false,
                        LocalDate.of(2026, 6, 15)),

                new Product(8, "Chancellery", 15, false,
                        LocalDate.of(2026, 8, 14))
        );

        // Завдання 2.2
        System.out.println("Book дорожче 250:");
        ProductService.getBooksMoreThen250Price(products)
                .forEach(System.out::println);

        // Завдання 2.2 — знижка
        System.out.println("\nBook зі знижкою 10%:");
        ProductService.getDiscount10Books(products)
                .forEach(System.out::println);

        // Завдання 3.2
        System.out.println("\nНайдешевший Book:");
        System.out.println(ProductService.getCheapestBook(products));

        // Завдання 4.2
        System.out.println("\nТри останні продукти:");
        ProductService.getLastThreeProducts(products)
                .forEach(System.out::println);

        // Завдання 5.2
        System.out.println("\nЗагальна вартість Book з ціною не більше 75 в поточному році:");
        System.out.println(ProductService.getTotalBooksPriceCurrentYearLess75(products));

        // Завдання 6.2
        System.out.println("\nГрупування продуктів:");
        ProductService.groupProductsByType(products)
                .forEach((type, productList) -> {
                    System.out.println(type + ":");
                    productList.forEach(System.out::println);
                });
    }
}