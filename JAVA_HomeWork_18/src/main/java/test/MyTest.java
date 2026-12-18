package test;

import annotations.AfterSuite;
import annotations.BeforeSuite;
import annotations.Test;

public class MyTest {
    @BeforeSuite
    public void before(){
        System.out.println("==Початок виконання тестів метод before==");
    }
    @Test(priority = 3)
    public void testThree(){
        System.out.println("==Виконується тест №3==");
    }

    @Test(priority = 1)
    public void testOne(){
        System.out.println("==Виконується тест №1==");
    }

    @Test(priority = 8)
    public void testEight(){
        System.out.println("==Виконується тест №8==");
    }

    @Test(priority = 2)
    public void testTwo(){
        System.out.println("==Виконується тест №2==");
    }
/*
    @Test(priority = 25)
    public void testError(){
        System.out.println("==Виконується тест №25(error)==");
    }
*/
    @AfterSuite
    public void after() {
        System.out.println("==Завершення виконання тестів метод after==");
    }
}
