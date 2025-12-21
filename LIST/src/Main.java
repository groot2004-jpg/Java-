public class Main {
    public static void main(String[] args) {
        AbstractList<String> arrayList = new ArrayList<>(5); // Начальная емкость 5
        System.out.println("--- Тестирование ArrayList ---");
        testList(arrayList);

        System.out.println("\n=====================================\n");

        AbstractList<String> linkedList = new LinkedList<>();
        System.out.println("--- Тестирование LinkedList ---");
        testList(linkedList);

        System.out.println("\n--- Тестирование ArrayList и его итератора ---");
        testIteratorFunctionality(arrayList);

        System.out.println("\n==================================================\n");

        System.out.println("--- Тестирование LinkedList и его итератора ---");
        testIteratorFunctionality(linkedList);

        // Дополнительный тест для проверки расширения массива
        System.out.println("\n--- Тест расширения массива при заполнении на 80% ---");
        testArrayExpansion();
    }

    public static void testList(AbstractList<String> list) {
        System.out.println("Тип класса: " + list.getClass().getSimpleName());
        System.out.println("Список пуст? " + list.isEmpty());

        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        System.out.println("После добавления 3 элементов: " + list);
        System.out.println("Размер: " + list.size());

        list.add(1, "Orange");
        System.out.println("После вставки 'Orange' по индексу 1: " + list);

        System.out.println("Элемент по индексу 2: " + list.get(2));

        list.set(0, "Apricot");
        System.out.println("После замены элемента 0: " + list);

        list.remove(3);
        System.out.println("После удаления элемента по индексу 3: " + list);

        System.out.println("Содержит 'Banana'? " + list.contains("Banana"));
        System.out.println("Содержит 'Grape'? " + list.contains("Grape"));

        list.clear();
        System.out.println("После очистки: " + list);
        System.out.println("Список пуст? " + list.isEmpty());

        // Добавляем элементы для дальнейших тестов
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
    }

    public static void testIteratorFunctionality(AbstractList<String> list) {
        System.out.println("Тип тестируемого класса: " + list.getClass().getSimpleName());

        System.out.println("\n1. Проверка на списке с элементами:");
        list.add("Элемент A");
        list.add("Элемент B");
        list.add("Элемент C");
        System.out.println("   Список для проверки: " + list);

        System.out.println("   Начинаем обход с помощью нашего Iterator...");
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            String element = iterator.next();
            System.out.println("     - Получен элемент: " + element);
        }
        System.out.println("   Обход завершен.");

        System.out.println("\n2. Проверка на пустом списке:");
        list.clear();
        System.out.println("   Список был очищен. Размер: " + list.size());
        Iterator<String> emptyIterator = list.iterator();
        System.out.println("   Вызов emptyIterator.hasNext() перед циклом: " + emptyIterator.hasNext());

        System.out.println("   Пытаемся начать обход пустого списка...");
        while (emptyIterator.hasNext()) {
            System.out.println("     - (Это сообщение никогда не должно появиться)");
            emptyIterator.next();
        }
        System.out.println("   Обход пустого списка корректно завершен.");
    }

    public static void testArrayExpansion() {
        ArrayList<Integer> list = new ArrayList<>(5); // Начальная емкость 5

        System.out.println("Добавляем элементы в ArrayList с начальной емкостью 5:");

        // Добавляем 4 элемента (80% от 5)
        for (int i = 1; i <= 4; i++) {
            list.add(i * 10);
            System.out.println("Добавлен " + (i * 10) + ", размер: " + list.size());
        }

        // 5-й элемент должен вызвать расширение
        list.add(50);
        System.out.println("Добавлен 50, размер: " + list.size());

        // Продолжаем добавлять
        for (int i = 6; i <= 10; i++) {
            list.add(i * 10);
            System.out.println("Добавлен " + (i * 10) + ", размер: " + list.size());
        }

        System.out.println("\nФинальный список: " + list);
        System.out.println("Размер списка: " + list.size());
    }
}