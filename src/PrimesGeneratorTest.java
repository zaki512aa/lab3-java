import java.util.*;

public class PrimesGeneratorTest {
    public static void main(String[] args) {
        int n = 10;
        PrimesGenerator gen = new PrimesGenerator(n);
        List<Integer> list = new ArrayList<>();

        System.out.print("Прямой порядок: ");
        Iterator<Integer> it = gen.iterator();
        while (it.hasNext()) {
            int p = it.next();
            list.add(p);
            System.out.print(p + " ");
        }
        System.out.println();

        Collections.reverse(list);
        System.out.print("Обратный порядок: ");
        Iterator<Integer> revIt = list.iterator();
        while (revIt.hasNext()) {
            System.out.print(revIt.next() + " ");
        }
        System.out.println();
    }
}