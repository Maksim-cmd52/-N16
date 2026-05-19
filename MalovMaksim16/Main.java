import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MyVector vector = new MyVector();

        while (true) {
            printMenu();
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Введіть число: ");
                        int val = Integer.parseInt(scanner.nextLine());
                        vector.add(val);
                        System.out.println("Елемент додано.");
                        break;
                        
                    case "2":
                        System.out.print("Введіть індекс: ");
                        int idxAdd = Integer.parseInt(scanner.nextLine());
                        System.out.print("Введіть число: ");
                        int valAdd = Integer.parseInt(scanner.nextLine());
                        vector.add(idxAdd, valAdd);
                        System.out.println("Елемент вставлено.");
                        break;
                        
                    case "3":
                        System.out.print("Введіть індекс для видалення: ");
                        int idxDel = Integer.parseInt(scanner.nextLine());
                        vector.remove(idxDel);
                        System.out.println("Елемент видалено.");
                        break;
                        
                    case "4":
                        System.out.print("Введіть індекс: ");
                        int idxGet = Integer.parseInt(scanner.nextLine());
                        System.out.println("Значення елемента: " + vector.get(idxGet));
                        break;
                        
                    case "5":
                        System.out.println("Кількість присутніх елементів: " + vector.getSize());
                        System.out.println("Поточна ємність буфера: " + vector.getCapacity());
                        break;
                        
                    case "6":
                        printVector(vector);
                        break;
                        
                    case "7":
                        System.out.println("Вихід з програми.");
                        return;
                        
                    default:
                        System.out.println("Помилка: Невірний вибір.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Помилка: Вводьте тільки цілі числа.");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("ПОМИЛКА АРГУМЕНТУ: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Меню роботи з Вектором ---");
        System.out.println("1 - Додати елемент в кінець");
        System.out.println("2 - Додати елемент за індексом");
        System.out.println("3 - Видалити елемент за індексом");
        System.out.println("4 - Отримати елемент за індексом");
        System.out.println("5 - Отримати інформацію про розмір та буфер");
        System.out.println("6 - Вивести весь вектор на екран");
        System.out.println("7 - Вихід");
        System.out.print("Оберіть дію: ");
    }

    private static void printVector(MyVector vector) {
        if (vector.getSize() == 0) {
            System.out.println("Вектор порожній.");
            return;
        }
        System.out.print("Вміст вектора: [");
        for (int i = 0; i < vector.getSize(); i++) {
            System.out.print(vector.get(i));
            if (i < vector.getSize() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}