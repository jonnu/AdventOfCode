package com.github.jonnu.advent.puzzle.y2024;

import com.github.jonnu.advent.common.ResourceReader;
import com.github.jonnu.advent.puzzle.Puzzle;
import com.google.common.collect.Sets;
import jakarta.inject.Inject;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;

import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@AllArgsConstructor(onConstructor = @__(@Inject))
public class Puzzle5 implements Puzzle {

    private final ResourceReader resourceReader;

    @Override
    @SneakyThrows
    public void solve() {

        Input input = Input.ORDERING_RULES;
        Map<Integer, Set<Integer>> orderingRules = new HashMap<>();
        List<List<Integer>> pagesToProduce = new ArrayList<>();

        try (BufferedReader reader = resourceReader.read("y2024/puzzle5.txt")) {
            String line = reader.readLine();
            while (line != null) {
                if (line.isEmpty() && Input.ORDERING_RULES.equals(input)) {
                    input = Input.PAGES_TO_PRODUCE;
                    line = reader.readLine();
                    continue;
                }
                switch (input) {
                    case ORDERING_RULES -> orderingRules.compute(
                            Integer.parseInt(line.substring(0, line.indexOf('|'))),
                            (k, v) -> v == null ? new HashSet<>() : v)
                            .add(Integer.parseInt(line.substring(line.indexOf('|') + 1)));
                    case PAGES_TO_PRODUCE -> pagesToProduce.add(Arrays.stream(line.split(","))
                            .map(Integer::parseInt)
                            .toList());
                }
                line = reader.readLine();
            }
        }

        final Map<Boolean, List<OrderedPages>> results = pagesToProduce.stream()
                .map(pages -> order(orderingRules, pages))
                .collect(Collectors.partitioningBy(OrderedPages::wasOrderedCorrectly));

        final long sumOfCorrectMiddlePages = results.get(true).stream()
                .mapToLong(OrderedPages::getMiddlePage)
                .sum();

        System.out.println("Sum of correctly-ordered middle pages: " + sumOfCorrectMiddlePages);

        final long sumOfIncorrectMiddlePages = results.get(false).stream()
                .mapToLong(OrderedPages::getMiddlePage)
                .sum();

        System.out.println("Sum of incorrectly-ordered middle pages: " + sumOfIncorrectMiddlePages);
    }

    private OrderedPages order(Map<Integer, Set<Integer>> orderingRules, List<Integer> pages) {
        List<Integer> result = new LinkedList<>();
        pages.forEach(page -> {
            final Set<Integer> intersection = Sets.intersection(orderingRules.getOrDefault(page, new HashSet<>()), Set.copyOf(result));
            if (!intersection.isEmpty()) {
                result.add(intersection.stream()
                        .mapToInt(result::indexOf)
                        .filter(x -> x >= 0)
                        .min()
                        .orElse(result.size()), page);
            } else {
                result.addLast(page);
            }
        });

        return new OrderedPages(pages, new ArrayList<>(result));
    }

    record OrderedPages(List<Integer> requested, List<Integer> reordered) {

        public boolean wasOrderedCorrectly() {
            return requested.equals(reordered);
        }

        public int getMiddlePage() {
            return reordered.get(Math.floorDiv(reordered.size(), 2));
        }
    }

    enum Input {
        ORDERING_RULES,
        PAGES_TO_PRODUCE
    }
}
