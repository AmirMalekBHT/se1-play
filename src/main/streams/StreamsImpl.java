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

        if (names == null || regex == null) {
            throw new IllegalArgumentException(
                    "names or regex argument is null.");
        }

        return names.stream()
                .filter(name -> name.matches(regex))
                .toList();
    }

    @Override
    public List<String> sortedNames(List<String> names, int limit) {

        if (names == null) {
            throw new IllegalArgumentException(
                    "names argument is null.");
        }

        if (limit < 0) {
            throw new IllegalArgumentException(
                    "limit argument is negative: " + limit + ".");
        }

        return names.stream()
                .sorted()
                .limit(limit)
                .toList();
    }

    @Override
    public List<String> sortedNamesByLength(List<String> names) {

        if (names == null) {
            throw new IllegalArgumentException(
                    "names argument is null.");
        }

        return names.stream()
                .sorted((n1, n2) -> {

                    int vergleich = Integer.compare(
                            n1.length(), n2.length());

                    if (vergleich != 0) {
                        return vergleich;
                    }

                    return n1.compareTo(n2);
                })
                .toList();
    }

    @Override
    public long calculateOrderValue(List<Order> orders) {
        if (orders == null) {
            throw new IllegalArgumentException("orders argument is null.");
        }

        return orders.stream()
                .mapToLong(order -> order.units() * order.unitPrice())
                .sum();
    }

    @Override
    public List<Order> sortOrdersByValue(List<Order> orders) {
        if (orders == null) {
            throw new IllegalArgumentException("orders argument is null.");
        }

        return orders.stream()
                .sorted((o1, o2) -> {
                    long wert1 = o1.units() * o1.unitPrice();
                    long wert2 = o2.units() * o2.unitPrice();

                    return Long.compare(wert2, wert1);
                })
                .toList();
    }
}