package concepts.streams;

import java.util.List;
import java.util.stream.Collectors;

public class MapFilterReduce {

    public static void main(String[] args) {
        List<String> strings = List.of("one", "two", "three", "four");
        var map = strings.stream().collect(Collectors.groupingBy(String::length, Collectors.counting()));
        map.forEach((key, value)-> IO.println(key + " :: " + value));

        /**
         * Map: transforms the type of the object but preserves the order ; Mapping is modelled by the **Function** functional interface.
         * Filter: Selects some of the objects and remove others; Filtering is modelled by a Predicate functional interface
         * Reduce: build complex strcutures with your data, and collect using Collector.
         * 
         * A Stream is an object that does not store any data
         * 
         * As long as you do not create any non-stream object in a stream pattern, no computation of your data is conducted.
         * Using streams is about creating pipeline of operations.
         * 
         * An operation that returns another stream is called an intermediate operation
         * An operation that returns something else, including void is called a terminal operation
         * 
         */

        List<String> strings2 = List.of("one", "two", "three", "four");
        long count = strings2.stream().mapToInt(String::length).filter(length -> length ==3).count();
        IO.println("count = " + count);
    }
    
}
