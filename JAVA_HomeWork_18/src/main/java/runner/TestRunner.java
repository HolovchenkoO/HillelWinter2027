package runner;

 import annotations.AfterSuite;
import annotations.BeforeSuite;
import annotations.Test;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TestRunner {

    public static void start(Class<?> testClass) {

        Method beforeMethod = null;
        Method afterMethod = null;

        List<Method> testMethods = new ArrayList<>();

        for (Method method : testClass.getDeclaredMethods()) {

            if (method.isAnnotationPresent(BeforeSuite.class)) {
                if (beforeMethod != null) {
                    throw new RuntimeException(
                            "Може бути тільки один метод @BeforeSuite"
                    );
                }
                beforeMethod = method;
            }

            else if (method.isAnnotationPresent(AfterSuite.class)) {
                if (afterMethod != null) {
                    throw new RuntimeException(
                            "Може бути тільки один метод @AfterSuite"
                    );
                }
                afterMethod = method;
            }

            else if (method.isAnnotationPresent(Test.class)) {

                int priority = method.getAnnotation(Test.class).priority();

                if (priority < 1 || priority > 10) {
                    throw new RuntimeException(
                            "Пріоритет повинен бути від 1 до 10: "
                                    + method.getName()
                    );
                }

                testMethods.add(method);
            }
        }

        testMethods.sort(
                Comparator.comparingInt(
                        method -> method.getAnnotation(Test.class).priority()
                )
        );

        try {
            Object testObject = testClass.getDeclaredConstructor().newInstance();

            if (beforeMethod != null) {
                invokeMethod(beforeMethod, testObject);
            }

             for (Method method : testMethods) {
                invokeMethod(method, testObject);
            }

            if (afterMethod != null) {
                invokeMethod(afterMethod, testObject);
            }

        } catch (Exception e) {
            throw new RuntimeException("Помилка виконання тестів", e);
        }
    }

    private static void invokeMethod(Method method, Object object)
            throws Exception {

        method.setAccessible(true);

        System.out.println("Виконується метод: " + method.getName());

        method.invoke(object);
    }
}

