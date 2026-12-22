package com.github.jonnu.advent.puzzle.y2026;

import com.github.jonnu.advent.common.ResourceReader;
import com.github.jonnu.advent.puzzle.Puzzle;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;

import jakarta.inject.Inject;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@AllArgsConstructor(onConstructor = @__(@Inject))
public class Puzzle4 implements Puzzle {

    private final ResourceReader resourceReader;

    @Override
    @SneakyThrows
    public void solve() {
        final Map<String, Integer> sum = new HashMap<>();
        try (BufferedReader reader = resourceReader.read("y2026/puzzle4.txt")) {
            String line = reader.readLine();
            while (line != null) {
                System.out.println(findInstruction(line));
                line = reader.readLine();
            }
        }
    }

    private Barcode findInstruction(final String barcode) {
        Map<String, List<Integer>> instructions = new HashMap<>();
        System.out.println("barcode: " + barcode);
        for (int i = 0; i < barcode.length(); i++) {
            if (barcode.charAt(i) == '?') {
                continue;
            }
            instructions.compute(barcode.substring(i, i + 1),
                    (k, v) -> v == null ? new ArrayList<>() : v)
                    .add(i);
        }
        if (instructions.size() == 1) {
            return new Barcode(
                    barcode,
                    instructions.keySet().iterator().next().repeat(barcode.length()),
                    1
            );
        }

        System.out.println("instructions: " + instructions);
        // first pass
        // ? = skip
        // chr = add int for pos to map?
        // map<char, list<int>>
        // { b: 2 }
        // ??b?????
        // 01234567
        return null;
    }

    record Barcode(String masked, String solved, int instructions) {}
}
