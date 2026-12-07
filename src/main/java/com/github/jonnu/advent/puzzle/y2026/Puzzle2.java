package com.github.jonnu.advent.puzzle.y2026;

import com.github.jonnu.advent.common.ResourceReader;
import com.github.jonnu.advent.puzzle.Puzzle;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;

import javax.inject.Inject;
import java.io.BufferedReader;
import java.util.HashMap;
import java.util.Map;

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
                MEMO.computeIfAbsent(key, pair -> {
                    int delta = CYCLE.indexOf(pair.right()) - CYCLE.indexOf(pair.left());
                    return CYCLE.indexOf(pair.right()) <= CYCLE.indexOf(pair.left()) ? CYCLE.length() - Math.abs(delta) : delta;
                });

                distance += MEMO.get(key);
                position++;
                current = next;

                if (position == input.length) {
                    complete = true;
                }
            }

            System.out.println("Distance travelled: " + distance);
        }
    }

    record Pair<T>(T left, T right) {}
}

