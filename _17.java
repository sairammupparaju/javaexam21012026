import java.util.*;
import java.util.stream.*;

class _17 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList(
                "java", "Python", "java", "C", "python", "Java"
        );
        List<String> result = names.stream()
                                   .map(String::toUpperCase)
                                   .distinct()
                                   .sorted()
                                   .collect(Collectors.toList());

        System.out.println(result);
    }
}
