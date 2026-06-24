public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тестування структури даних та Exception Handling ===");

        try {
            System.out.println("\nСпроба створити список з некоректним capacity...");
            MyLinkedList brokenList = new MyLinkedList(-5);
        } catch (InvalidCapacityException e) {
            System.out.println("Перехоплено неконтрольоване виключення: " + e.getMessage());
        }

        MyLinkedList list = new MyLinkedList(3);

        try {
            System.out.println("\nСпроба отримати елемент з порожнього списку...");
            list.get(0);
        } catch (EmptyListException e) {
            System.out.println("Перехоплено неконтрольоване виключення: " + e.getMessage());
        }

        try {
            list.addFirst(10);
            list.addLast(30);
            list.add(1, 20);
            System.out.println("\nЕлементи успішно додано.");
            System.out.println("Поточний розмір (Size): " + list.getSize());
            System.out.println("Макс. ємність (Capacity): " + list.getCapacity());
        } catch (InvalidDataValueException | ListOverflowException e) {
            System.out.println("Помилка при додаванні: " + e.getMessage());
        }

        try {
            System.out.println("\nСпроба додати некоректне (від'ємне) значення...");
            list.addFirst(-999);
        } catch (InvalidDataValueException e) {
            System.out.println("Перехоплено контрольоване виключення: " + e.getMessage());
        } catch (ListOverflowException e) {
            System.out.println("Перехоплено переповнення: " + e.getMessage());
        }

        try {
            System.out.println("\nСпроба додати 4-й елемент у список з ємністю 3...");
            list.addLast(40);
        } catch (ListOverflowException e) {
            System.out.println("Перехоплено контрольоване виключення: " + e.getMessage());
        } catch (InvalidDataValueException e) {
            System.out.println("Некоректні дані: " + e.getMessage());
        }

        try {
            System.out.println("\nСпроба отримати елемент за неіснуючим індексом (індекс 5)...");
            list.get(5);
        } catch (ListIndexOutOfBoundsException e) {
            System.out.println("Перехоплено неконтрольоване виключення: " + e.getMessage());
        }

        System.out.println("\nВидаляємо елемент за індексом 1 (значення 20)...");
        list.remove(1);
        System.out.println("Новий елемент за індексом 1: " + list.get(1) + " (має бути 30)");
        System.out.println("Розмір після видалення: " + list.getSize());

        System.out.println("\nОчищення списку...");
        list.clear();
        System.out.println("Розмір після очищення: " + list.getSize());
    }
}