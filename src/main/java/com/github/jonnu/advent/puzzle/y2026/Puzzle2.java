package com.github.jonnu.advent.puzzle.y2026;

import com.github.jonnu.advent.common.ResourceReader;
import com.github.jonnu.advent.puzzle.Puzzle;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;

import jakarta.inject.Inject;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

@AllArgsConstructor(onConstructor = @__(@Inject))
public class Puzzle2 implements Puzzle {

    private static final String CYCLE = "roygbv";
    private static final Map<Pair<Character>, Integer> MEMO = new HashMap<>();

    private final ResourceReader resourceReader;

    @Override
    @SneakyThrows
    public void solve() {

        int position = 0;
        int distance = 0;
        char current = 'r';
        boolean complete = false;

        try (BufferedReader reader = resourceReader.read("y2026/puzzle2.txt")) {
            char[] input = reader.readLine().toCharArray();

            while (!complete) {
                char next = input[position];
                Pair<Character> key = new Pair<>(current, next);
                MEMO.computeIfAbsent(key, pair -> distance(pair.left(), pair.right()));
                distance += MEMO.get(key);
                position++;
                current = next;

                if (position == input.length) {
                    complete = true;
                }
            }

            System.out.println("Distance travelled: " + distance);

            // part 2.
            int max = 0;
            List<Character> candidates = new ArrayList<>(IntStream.range(0, input.length)
                    .mapToObj(x -> input[x])
                    .toList());

            final AtomicInteger next = new AtomicInteger('r');
            char[] program = new char[input.length];
            while (!candidates.isEmpty()) {
                candidates.sort(Comparator.comparingInt(c -> -distance((char) next.get(), c)));
                char best = candidates.removeFirst();
                program[input.length - candidates.size() - 1] = best;
                max += distance((char) next.get(), best);
                next.set(best);
            }

            System.out.println("Maximum distance travelled: " + max + " with " + new String(program));
        }
    }

    private static int distance(char first, char second) {
        int delta = CYCLE.indexOf(second) - CYCLE.indexOf(first);
        return CYCLE.indexOf(second) <= CYCLE.indexOf(first) ? CYCLE.length() - Math.abs(delta) : delta;
    }

    record Pair<T>(T left, T right) {}
}
