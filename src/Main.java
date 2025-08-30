import java.util.Arrays;
import java.util.Scanner;


    public class Main {

    // Определяем функциональный интерфейс с методом compare, который будет использоваться для сравнения двух целых чисел
    @FunctionalInterface
    interface Interface {
        boolean compare(int a, int b);
    }

    // Метод для сортировки массива вставками
    public static void insertionSort(int[] sortArr, Interface a) {
        // Проходим по массиву начиная со второго элемента
        for (int i = 1; i < sortArr.length; i++) {
            int temp = sortArr[i]; // Сохраняем текущий элемент
            int j;
            // Перемещаем элементы массива, которые больше (или меньше, в зависимости от функции сравнения) текущего элемента
            for (j = i; j > 0 && a.compare(temp, sortArr[j - 1]); j--) {
                sortArr[j] = sortArr[j - 1]; // Сдвигаем элементы вправо
            }
            sortArr[j] = temp; // Вставляем текущий элемент на его правильное место
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Создаем объект Scanner для чтения ввода

        System.out.print("Введите размер массива: "); // Запрашиваем у пользователя размер массива
        int size = scanner.nextInt(); // Читаем размер массива

        int[] numbers = new int[size]; // Инициализируем массив заданного размера

        System.out.println("Введите " + size + " целых чисел:"); // Запрашиваем ввод целых чисел
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt(); // Заполняем массив введенными числами
        }

        // Сортируем массив по возрастанию, передавая лямбда-выражение для сравнения
        insertionSort(numbers, (a, b) -> a < b);
        System.out.println("Сортировка по возрастанию: " + Arrays.toString(numbers)); // Выводим отсортированный массив

        // Сортируем массив по убыванию, передавая лямбда-выражение для сравнения
        insertionSort(numbers, (a, b) -> a > b);
        System.out.println("Сортировка по убыванию: " + Arrays.toString(numbers)); // Выводим отсортированный массив
    }
}