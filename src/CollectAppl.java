import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CollectAppl {
    public static void main(String[] args) {
        Movie[] movies = {new Movie("a", 2020, 4.0),
                new Movie("b", 2022, 4.5),
                new Movie("c", 2020, 3.0),
                new Movie("d", 2022, 4.5),
                new Movie("e", 2022, 3.5),
                new Movie("h", 2020, 3.0),};
        Map<Double, List<Movie>> collectMapOfList = Arrays.stream(movies)
                .collect(Collectors.groupingBy(r -> r.rating));
        System.out.println(collectMapOfList);
        Map<Boolean, List<Movie>> list_1 = Arrays.stream(movies)
                .collect(Collectors.partitioningBy(y -> y.year == 2020));
        System.out.println(list_1);
        List<Integer> nums = List.of(1, 3, 4, 5, 3, 6, 7, 9);
        Map<Boolean, List<Integer>> parts = nums.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(parts);
        System.out.println(Stream.of("dss", "sedfrswe", "er", "sdefrswe").collect(Collectors.joining("!!!", "ne", "!??")));
        //mapping
        List<String> list_2 = Arrays.stream(movies).collect(Collectors.mapping(m -> m.title, Collectors.toList()));
        System.out.println(list_2);
        Map<Integer, List<String>> titlesNyYear = Arrays.stream(movies).
                collect(Collectors.groupingBy(m -> m.year, Collectors.mapping(m -> m.title, Collectors.toList())));
        System.out.println(titlesNyYear);
        //teeing
        String minMax = Stream.of("one", "two", "three", "four", "five", "six", "seven")
                .collect(Collectors.teeing(
                        Collectors.minBy(Comparator.comparingInt(String::length)),
                        Collectors.maxBy(Comparator.comparingInt(String::length)),
                        (min, max) -> "min value " + min.orElse(null) +
                                " and max value " + max.orElse(null)
                ));
        System.out.println(minMax);
    }
}
