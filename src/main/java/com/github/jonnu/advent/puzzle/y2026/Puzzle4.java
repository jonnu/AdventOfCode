package com.github.jonnu.advent.puzzle.y2026;

import com.github.jonnu.advent.common.ResourceReader;
import com.github.jonnu.advent.puzzle.Puzzle;
import jakarta.inject.Inject;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;

import java.io.BufferedReader;
import java.util.stream.IntStream;

@AllArgsConstructor(onConstructor = @__(@Inject))
public class Puzzle4 implements Puzzle {

    private final ResourceReader resourceReader;

    @Override
    @SneakyThrows
    public void solve() {

        long instructions = 0;
        StringBuilder barcode = new StringBuilder();

        try (BufferedReader reader = resourceReader.read("y2026/puzzle4.txt")) {
            String line = reader.readLine();
            while (line != null) {
                barcode.append(line);
                instructions += numberOfInstructions(line);
                line = reader.readLine();
            }
        }

        System.out.println("Total required instructions: " + instructions);
        System.out.println("Total required for single barcode: " + numberOfInstructions(barcode.toString()));
    }

    private int numberOfInstructions(final String barcode) {
        return IntStream.rangeClosed(1, barcode.length())
                .filter(len -> validSequence(barcode, len))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No valid step for barcode " + barcode));
    }

    private boolean validSequence(final String barcode, final int step) {
        return IntStream.range(0, step)
                .allMatch(group -> IntStream.iterate(group, i -> i < barcode.length(), i -> i + step)
                        .map(barcode::charAt)
                        .filter(c -> c != '?')
                        .distinct()
                        .limit(2)
                        .count() <= 1);
    }
}
