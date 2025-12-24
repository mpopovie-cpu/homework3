package ru.otus.java.basic;

import java.util.Scanner;

public class homework {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[][] array = {
                { 1, -2,  3},
                {-4,  5,  6},
                { 7,  8, -9}
        };

        // 1. Сумма положительных элементов
        System.out.println("Sum of positive elements: " + sumOfPositiveElements(array));

        // 2. Квадрат из * (размер через Scanner)
        System.out.print("Enter square size: ");
        int size = scanner.nextInt();
        printSquare(size);

        // 3. Зануление диагонали
        zeroDiagonal(array);
        System.out.println("Array after zeroing diagonal:");
        printArray(array);

        // 4. Максимальный элемент
        System.out.println("Max element: " + findMax(array));

        // 5. Сумма элементов второй строки
        System.out.println("Second row sum: " + sumOfSecondRow(array));
    }

    // 1. Сумма положительных элементов
    public static int sumOfPositiveElements(int[][] array) {
        int sum = 0;
        for (int[] row : array) {
            for (int value : row) {
                if (value > 0) {
                    sum += value;
                }
            }
        }
        return sum;
    }

    // 2. Печать квадрата из *
    public static void printSquare(int size) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // 3. Зануление главной диагонали
    public static void zeroDiagonal(int[][] array) {
        int min = Math.min(array.length, array[0].length);
        for (int i = 0; i < min; i++) {
            array[i][i] = 0;
        }
    }

    // 4. Поиск максимального элемента
    public static int findMax(int[][] array) {
        int max = array[0][0];
        for (int[] row : array) {
            for (int value : row) {
                if (value > max) {
                    max = value;
                }
            }
        }
        return max;
    }

    // 5. Сумма элементов второй строки
    public static int sumOfSecondRow(int[][] array) {
        if (array.length < 2) {
            return -1;
        }
        int sum = 0;
        for (int value : array[1]) {
            sum += value;
        }
        return sum;
    }

    // Вспомогательный метод для печати массива
    public static void printArray(int[][] array) {
        for (int[] row : array) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}