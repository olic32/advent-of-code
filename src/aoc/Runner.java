package aoc;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Function;


public final class Runner {
    private Runner() {}

    public static void run(Day day, String[] args) {
        String fileName = args.length > 0 ? args[0] : "input.txt";
        if (!fileName.contains(".")) fileName += ".txt"; // allow "example" as shorthand for example.txt

        String pkg = day.getClass().getPackageName().replace('.', '/');
        Path inputPath = Path.of("src", pkg, fileName);

        String input;
        try {
            input = Files.readString(inputPath).stripTrailing();
        } catch (IOException e) {
            System.err.println("Could not read " + inputPath.toAbsolutePath());
            System.err.println("Paste your puzzle input into that file (run from the project root).");
            System.exit(1);
            return;
        }

        System.out.println("== " + day.getClass().getSimpleName() + " (" + fileName + ") ==");
        time("Part 1", day::part1, input);
        time("Part 2", day::part2, input);
    }

    /** Reads a file from a day's folder, e.g. readInput(Day02.class, "example.txt"). Handy in tests. */
    public static String readInput(Class<? extends Day> dayClass, String fileName) {
        Path path = Path.of("src", dayClass.getPackageName().replace('.', '/'), fileName);
        try {
            return Files.readString(path).stripTrailing();
        } catch (IOException e) {
            throw new java.io.UncheckedIOException("Could not read " + path.toAbsolutePath(), e);
        }
    }

    private static void time(String label, Function<String, Object> part, String input) {
        long start = System.nanoTime();
        Object answer = part.apply(input);
        double ms = (System.nanoTime() - start) / 1_000_000.0;
        System.out.printf("%s: %s   (%.1f ms)%n", label, answer, ms);
    }
}
