package streams;

import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Stream;

class StreamsImpl implements Streams {

    private final Random rand = new Random();

    @Override
    public Stream<Integer> tenRandomNumbers() {
        return Stream.generate(() -> rand.nextInt(1000))
                .limit(10);
    }

    @Override
    public Stream<Integer> tenEvenRandomNumbers() {
        return Stream.generate(() -> rand.nextInt(1000))
                .filter(n -> n > 0 && n % 2 == 0)
                .limit(10);
    }

   @Override
    public Stream<Integer> tenSortedEvenRandomNumbers() {
        return tenEvenRandomNumbers()
                .sorted();
    }

    @Override
    public List<Integer> filteredNumbers(
            Function<Integer, Boolean> filterFunction, int limit) {

        return Stream.generate(() -> rand.nextInt(1000))
                .filter(n -> filterFunction.apply(n))
                .limit(limit)
                .toList();
    }

    @Override
    public List<String> filteredNames(List<String> names, String regex) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<String> sortedNames(List<String> names, int limit) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<String> sortedNamesByLength(List<String> names) {
        throw new UnsupportedOperationException();
    }

    @Override
    public long calculateOrderValue(List<Order> orders) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<Order> sortOrdersByValue(List<Order> orders) {
        throw new UnsupportedOperationException();
    }
}