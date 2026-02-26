import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Task1 {
    public static Collection<String> removeDuplicates(List<String> list) {
        Set<String> set = new HashSet<>(list);
        return set;
    }
}