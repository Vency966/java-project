public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тест 1: getMax() ===");
        ArrayClass arr1 = new ArrayClass(10);
        System.out.println("Пустой массив: " + arr1.getMax());

        arr1.insert(5);
        arr1.insert(15);
        arr1.insert(10);
        System.out.print("Массив: ");
        arr1.display();
        System.out.println("Максимум: " + arr1.getMax());

        System.out.println("\n=== Тест 2: removeMax() ===");
        System.out.println("Удален: " + arr1.removeMax());
        System.out.print("После удаления: ");
        arr1.display();

        System.out.println("\n=== Тест 3: noDups() ===");
        ArrayClass arr2 = new ArrayClass(10);
        arr2.insert(5);
        arr2.insert(5);
        arr2.insert(10);
        arr2.insert(5);
        arr2.insert(15);
        arr2.insert(10);
        System.out.print("С дубликатами: ");
        arr2.display();

        arr2.noDups();
        System.out.print("Без дубликатов: ");
        arr2.display();

        System.out.println("\n=== Комплексный тест ===");
        while (arr2.size() > 0) {
            System.out.println("Удаляем максимум: " + arr2.removeMax());
            System.out.print("Осталось: ");
            arr2.display();
        }
    }
}