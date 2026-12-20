package com.github.jonnu.advent.puzzle.y2026;

import com.github.jonnu.advent.common.ResourceReader;
import com.github.jonnu.advent.puzzle.Puzzle;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;

import jakarta.inject.Inject;
import java.io.BufferedReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@AllArgsConstructor(onConstructor = @__(@Inject))
public class Puzzle1 implements Puzzle {

    private final ResourceReader resourceReader;

    @Override
    @SneakyThrows
    public void solve() {
        final Map<String, Integer> sum = new HashMap<>();
        try (BufferedReader reader = resourceReader.read("y2026/puzzle1.txt")) {
            String line = reader.readLine();
            while (line != null) {
                sum.compute(line, (k, v) -> v == null ? 1 : v + 1);
                line = reader.readLine();
            }
        }

        final List<String> sorted = sum.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Integer::compareTo))
                .map(Map.Entry::getKey)
                .toList();

        final long mostFrequentMultiplied = sorted
                .reversed()
                .subList(0, 3)
                .stream()
                .mapToInt(Integer::parseInt)
                .reduce(1, Math::multiplyExact);

        final long leastFrequentMultiplied = sorted
                .subList(0, 3)
                .stream()
                .mapToInt(Integer::parseInt)
                .reduce(1, Math::multiplyExact);

        System.out.println("most frequent ids : " + mostFrequentMultiplied);
        System.out.println("least frequent ids: " + leastFrequentMultiplied);
    }
}
