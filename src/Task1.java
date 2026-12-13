import java.util.*;

public class Task1 {
    public static void main(String[] args) {
        int n = 15;
        Random rand = new Random();

        // 1. массив случайных чисел от 0 до 100
        Integer[] arr = new Integer[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(101);
        }
        System.out.println("1. Массив: " + Arrays.toString(arr));

        // 2. список из массива
        List<Integer> list = new ArrayList<>(Arrays.asList(arr));
        System.out.println("2. Список: " + list);

        // 3. сортировка по возрастанию
        Collections.sort(list);
        System.out.println("3. По возрастанию: " + list);

        // 4. в обратном порядке
        Collections.sort(list, Collections.reverseOrder());
        System.out.println("4. По убыванию: " + list);

        // 5. перемешиваем
        Collections.shuffle(list);
        System.out.println("5. Перемешанный: " + list);

        // 6. сдвиг на 1
        Collections.rotate(list, 1);
        System.out.println("6. Сдвиг на 1: " + list);

        // копия списка, чтобы дальше нормально посчитать уникальные, дубликаты и вхождения
        List<Integer> copy = new ArrayList<>(list);

        // 7. только уникальные
        List<Integer> unique = new ArrayList<>();
        for (Integer x : copy) {
            if (Collections.frequency(copy, x) == 1) {
                unique.add(x);
            }
        }
        System.out.println("7. Уникальные: " + unique);

        // 8. только дубликаты
        List<Integer> dupes = new ArrayList<>();
        for (Integer x : copy) {
            if (Collections.frequency(copy, x) > 1 && !dupes.contains(x)) {
                dupes.add(x);
            }
        }
        System.out.println("8. Дубликаты: " + dupes);

        // 9. обратно в массив
        Integer[] newArr = copy.toArray(new Integer[0]);
        System.out.println("9. Снова массив: " + Arrays.toString(newArr));

        // 10. сколько раз каждое число встретилось
        System.out.println("10. Вхождения:");
        Set<Integer> nums = new TreeSet<>(copy);
        for (Integer x : nums) {
            System.out.println(x + " - " + Collections.frequency(copy, x));
        }
    }
}