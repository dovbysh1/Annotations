package app;

import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) {
        // Демонстрація роботи методів
        int[] array = ArrayUtils.generateRandomArray(10, 100);
        System.out.println("Початковий масив:");
        ArrayUtils.printArray(array);

        ArrayUtils.mergeSort(array);
        System.out.println("Відсортований масив:");
        ArrayUtils.printArray(array);

        int target = array[5];
        int index = ArrayUtils.binarySearch(array, target);
        System.out.println("Елемент " + target + " знайдено на позиції: " + index);

        // Виведення інформації про анотації методів
        System.out.println("\n=== ІНФОРМАЦІЯ ПРО МЕТОДИ ===");
        printMethodAnnotations(ArrayUtils.class);
    }

    private static void printMethodAnnotations(Class<?> clazz) {
        Method[] methods = clazz.getDeclaredMethods();

        for (Method method : methods) {
            if (method.isAnnotationPresent(Author.class) &&
                    method.isAnnotationPresent(MethodInfo.class)) {

                Author author = method.getAnnotation(Author.class);
                MethodInfo methodInfo = method.getAnnotation(MethodInfo.class);

                System.out.println("\nМетод: " + method.getName());
                System.out.println("Інформація про метод:");
                System.out.println("  Назва: " + methodInfo.name());
                System.out.println("  Тип повернення: " + methodInfo.returnType());
                System.out.println("  Опис: " + methodInfo.description());
                System.out.println("  Версія: " + methodInfo.version());

                System.out.println("Інформація про автора:");
                System.out.println("  Автор: " + author.firstName() + " " + author.lastName());
                if (!author.email().isEmpty()) {
                    System.out.println("  Email: " + author.email());
                }
                System.out.println("----------------------------------------");
            }
        }
    }
}
