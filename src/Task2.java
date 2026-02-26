import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class Task2 {
    public static void compareLists() {
        final int ELEMENTS = 1_000_000;
        final int GETS = 100_000;

        List<Integer> arrayList = new ArrayList<>();
        long start = System.currentTimeMillis();
        for (int i = 0; i < ELEMENTS; i++) {
            arrayList.add(i);
        }
        long end = System.currentTimeMillis();
        long addArrayListTime = end - start;

        List<Integer> linkedList = new LinkedList<>();
        start = System.currentTimeMillis();
        for (int i = 0; i < ELEMENTS; i++) {
            linkedList.add(i);
        }
        end = System.currentTimeMillis();
        long addLinkedListTime = end - start;

        Random random = new Random();
        start = System.currentTimeMillis();
        for (int i = 0; i < GETS; i++) {
            int index = random.nextInt(ELEMENTS);
            arrayList.get(index);
        }
        end = System.currentTimeMillis();
        long getArrayListTime = end - start;

        start = System.currentTimeMillis();
        for (int i = 0; i < GETS; i++) {
            int index = random.nextInt(ELEMENTS);
            linkedList.get(index);
        }
        end = System.currentTimeMillis();
        long getLinkedListTime = end - start;

        System.out.println("Добавление 1 млн элементов:");
        System.out.println("  ArrayList:   " + addArrayListTime + " мс");
        System.out.println("  LinkedList:  " + addLinkedListTime + " мс");
        System.out.println("Выборка 100 тыс. случайных элементов по индексу:");
        System.out.println("  ArrayList:   " + getArrayListTime + " мс");
        System.out.println("  LinkedList:  " + getLinkedListTime + " мс");

        /*Добавление 1 млн элементов:
        ArrayList:   19 мс
        LinkedList:  124 мс
        Выборка 100 тыс. случайных элементов по индексу:
        ArrayList:   6 мс
        LinkedList:  87956 мс

        На моем компьютере такие результаты. Так как ArrayList обращается к элементам массива напрямую через индекс,
        его операция проходит намного быстрее чем у LinkedList, LinkedList хранит список по цепочке обращаясь каждый раз только к сл элементу в списке
        через Node<E> NextNode, так можно сделать вывод что чем больше список тем дольше времени на обработку потребуется для LinkedList, как для ArrayList
        результат почти никак не изменится.*/
    }
}