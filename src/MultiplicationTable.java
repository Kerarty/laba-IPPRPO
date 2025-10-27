import java.util.Scanner;

public class MultiplicationTable {

    // Метод для простого вывода таблицы умножения с табуляцией
    public static void printSimpleTable() {
        System.out.println("=== ПРОСТАЯ ТАБЛИЦА УМНОЖЕНИЯ ===");
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 10; j++) {
                System.out.print(i + " x " + j + " = " + (i * j) + "\t");
            }
            System.out.println();
        }
    }

    // Метод для форматированного вывода с использованием printf
    public static void printFormattedTable() {
        System.out.println("\n=== ФОРМАТИРОВАННАЯ ТАБЛИЦА УМНОЖЕНИЯ ===");

        // Заголовок таблицы
        System.out.printf("%4s", "|");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%4d", i);
        }
        System.out.println();

        // Разделительная линия
        System.out.printf("%4s", "|");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%4s", "----");
        }
        System.out.println();

        // Тело таблицы
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%2d |", i);
            for (int j = 1; j <= 10; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
    }

    // Метод для вывода таблицы с выделением квадратов чисел
    public static void printSquaresTable() {
        System.out.println("\n=== ТАБЛИЦА С ВЫДЕЛЕНИЕМ КВАДРАТОВ ===");

        System.out.printf("%4s", "|");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%4d", i);
        }
        System.out.println();

        System.out.printf("%4s", "|");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%4s", "----");
        }
        System.out.println();

        for (int i = 1; i <= 10; i++) {
            System.out.printf("%2d |", i);
            for (int j = 1; j <= 10; j++) {
                if (i == j) {
                    // Квадраты чисел выделяем звёздочками
                    System.out.printf("%2d* ", i * j);
                } else {
                    System.out.printf("%4d", i * j);
                }
            }
            System.out.println();
        }
        System.out.println("* - квадрат числа");
    }

    // Метод для интерактивного меню
    public static void showMenu() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== ВЫБЕРИТЕ ТИП ТАБЛИЦЫ УМНОЖЕНИЯ ===");
            System.out.println("1. Простая таблица (с табуляцией)");
            System.out.println("2. Форматированная таблица (с printf)");
            System.out.println("3. Таблица с выделением квадратов");
            System.out.println("4. Показать все таблицы");
            System.out.println("0. Выход");
            System.out.print("Ваш выбор: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    printSimpleTable();
                    break;
                case 2:
                    printFormattedTable();
                    break;
                case 3:
                    printSquaresTable();
                    break;
                case 4:
                    printSimpleTable();
                    printFormattedTable();
                    printSquaresTable();
                    break;
                case 0:
                    System.out.println("До свидания!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный выбор! Попробуйте снова.");
            }
        }
    }

    // Главный метод
    public static void main(String[] args) {
        System.out.println("ТАБЛИЦА УМНОЖЕНИЯ ОТ 1 ДО 10");
        System.out.println("=============================");

        // Если есть аргументы командной строки, используем их
        if (args.length > 0) {
            switch (args[0].toLowerCase()) {
                case "simple":
                    printSimpleTable();
                    break;
                case "formatted":
                    printFormattedTable();
                    break;
                case "squares":
                    printSquaresTable();
                    break;
                default:
                    System.out.println("Неизвестный аргумент. Доступные варианты:");
                    System.out.println("simple, formatted, squares");
            }
        } else {
            // Иначе запускаем интерактивное меню
            showMenu();
        }
    }
}