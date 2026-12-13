import java.util.*;

public class Task3 {
    public static void main(String[] args) {
        List<Human> humans = Arrays.asList(
                new Human("Иван", "Петров", 20),
                new Human("Анна", "Иванова", 19),
                new Human("Сергей", "Сидоров", 22),
                new Human("Дмитрий", "Петров", 19),
                new Human("Иван", "Петров", 20)
        );

        // HashSet
        Set<Human> hashSet = new HashSet<>(humans);
        System.out.println("HashSet:");
        for (Human h : hashSet) System.out.println(h);

        // LinkedHashSet
        Set<Human> linkedHashSet = new LinkedHashSet<>(humans);
        System.out.println("\nLinkedHashSet:");
        for (Human h : linkedHashSet) System.out.println(h);

        // TreeSet (обычный)
        Set<Human> treeSet = new TreeSet<>(humans);
        System.out.println("\nTreeSet (Comparable):");
        for (Human h : treeSet) System.out.println(h);

        // TreeSet с компаратором по фамилии
        Set<Human> byLastName = new TreeSet<>(new HumanComparatorByLastName());
        byLastName.addAll(humans);
        System.out.println("\nTreeSet (по фамилии):");
        for (Human h : byLastName) System.out.println(h);

        // TreeSet с анонимным компаратором по возрасту
        Set<Human> byAge = new TreeSet<>(new Comparator<Human>() {
            @Override
            public int compare(Human o1, Human o2) {
                return Integer.compare(o1.getAge(), o2.getAge());
            }
        });
        byAge.addAll(humans);
        System.out.println("\nTreeSet (по возрасту):");
        for (Human h : byAge) System.out.println(h);

        /*
         * Почему выводы разные:
         * 1. HashSet убирает полные дубликаты (через equals и hashCode), но элементы выводит вразброс.
         * 2. LinkedHashSet тоже убирает дубликаты, но сохраняет тот порядок, в котором мы их добавляли.
         * 3. Обычный TreeSet сортирует через compareTo (фамилия -> имя -> возраст).
         * 4. TreeSet с HumanComparatorByLastName сортирует только по фамилии. Так как для TreeSet
         *    элементы считаются одинаковыми, если compare() вернул 0, второй Петров просто не добавился.
         * 5. TreeSet по возрасту сортирует от младшего к старшему, и по той же причине из двух
         *    людей по 19 лет остался только первый.
         */
    }
}