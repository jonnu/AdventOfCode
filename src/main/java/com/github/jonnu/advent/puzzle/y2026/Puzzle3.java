package com.github.jonnu.advent.puzzle.y2026;

import com.github.jonnu.advent.common.ResourceReader;
import com.github.jonnu.advent.common.geometry.Point;
import com.github.jonnu.advent.puzzle.Puzzle;
import com.google.common.collect.Sets;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;

import jakarta.inject.Inject;
import java.io.BufferedReader;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@AllArgsConstructor(onConstructor = @__(@Inject))
public class Puzzle3 implements Puzzle {

    private final ResourceReader resourceReader;

    @Override
    @SneakyThrows
    public void solve() {
        int y = 0;
        final Set<Point> trees = new HashSet<>();
        try (BufferedReader reader = resourceReader.read("y2026/puzzle3.txt")) {
            String line = reader.readLine();
            while (line != null) {
                for (int x = 0; x < line.length(); x++) {
                    if (line.charAt(x) == '.') {
                        continue;
                    }
                    trees.add(new Point(x, y));
                }
                line = reader.readLine();
                y++;
            }
        }

        // bounds
        final Point maxima = new Point(
            trees.stream().mapToInt(Point::getX).summaryStatistics().getMax(),
            trees.stream().mapToInt(Point::getY).summaryStatistics().getMax()
        );

        long squares = trees.stream()
                .mapToLong(origin -> IntStream.rangeClosed(0, maxima.getX() - origin.getX())
                        .filter(magnitude -> magnitude > 0)
                        .mapToObj(magnitude -> getSquarePoints(origin, magnitude))
                        .filter(trees::containsAll)
                        .distinct()
                        .count())
                .sum();

        System.out.println("Number of squares: " + squares);

        final Set<Set<Point>> rotatableSquares = Sets.cartesianProduct(List.of(trees, trees))
                .stream()
                .filter(pair -> !pair.getFirst().equals(pair.getLast()))
                .map(pair -> new Pair<>(pair.getFirst(), pair.getLast()))
                .flatMap(pair -> potentialSquare(trees, pair).stream())
                .collect(Collectors.toSet());

        System.out.println("Number of squares (allowing for rotation): " + rotatableSquares.size());
    }

    private Optional<Set<Point>> potentialSquare(final Set<Point> forest, final Pair<Point> trees) {

        final Point vector = new Point(
                trees.right().getX() - trees.left().getX(),
                trees.right().getY() - trees.left().getY()
        );

        final Set<Point> potentialSquare = Set.of(
                trees.left(),
                trees.right(),
                new Point(trees.left().getX() - vector.getY(), trees.left().getY() + vector.getX()),
                new Point(trees.right().getX() - vector.getY(), trees.right().getY() + vector.getX())
        );

        return forest.containsAll(potentialSquare) ? Optional.of(potentialSquare) : Optional.empty();
    }

    private Set<Point> getSquarePoints(Point point, int magnitude) {
        return Set.of(
                point,
                new Point(point.getX() + magnitude, point.getY()),
                new Point(point.getX(), point.getY() + magnitude),
                new Point(point.getX() + magnitude, point.getY() + magnitude)
        );
    }

    record Pair<T>(T left, T right) {}
}
