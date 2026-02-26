import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Task3 {
    public static List<Integer> intersection(List<Integer> list1, List<Integer> list2) {
        Set<Integer> set1 = new HashSet<>(list1);
        Set<Integer> resultSet = new HashSet<>();
        for (int num : list2) {
            if (set1.contains(num)) {
                resultSet.add(num);
            }
        }
        return new ArrayList<>(resultSet);
    }
}