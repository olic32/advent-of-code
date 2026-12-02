package aoc.day01;

import aoc.Day;
import aoc.Runner;

import java.util.*;
import java.util.stream.Collectors;

public class Day01 implements Day {
    public static void main(String[] args) {
        Runner.run(new Day01(), args);
    }

    @Override
    public Object part1(String input) {
        var lines = input.lines().toList();

        HashMap<String,Integer> numberOfEntries = new HashMap<>();
        //for each entry in the list, check how many times it appears
        for (String thisEntry : lines) {

            if (numberOfEntries.containsKey(thisEntry)) {

                numberOfEntries.put(thisEntry, numberOfEntries.get(thisEntry) + 1);

            } else {

                numberOfEntries.put(thisEntry, 1);

            }

        }

        //get smallest value whilst more than three entries remain

        while (numberOfEntries.size() > 3) {

            //get smallest entries and remove them from the hashap
            int min = Collections.min(numberOfEntries.values());

            Set<String> keys = numberOfEntries.entrySet()
                    .stream()
                    .filter(entry -> Objects.equals(entry.getValue(), min))
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toSet());

            keys.forEach(numberOfEntries::remove);

        }


        int[] finalKeys = numberOfEntries.keySet()
                .stream()
                .mapToInt(Integer::parseInt)
                .toArray();

        System.out.println(Arrays.toString(finalKeys));

        int result = (finalKeys[0] * finalKeys[1] * finalKeys[2]);

        System.out.println(result);


        return result;
    }

    @Override
    public Object part2(String input) {
        var lines = input.lines().toList();

        HashMap<String,Integer> numberOfEntries = new HashMap<>();
        //for each entry in the list, check how many times it appears
        for (String thisEntry : lines) {

            if (numberOfEntries.containsKey(thisEntry)) {

                numberOfEntries.put(thisEntry, numberOfEntries.get(thisEntry) + 1);

            } else {

                numberOfEntries.put(thisEntry, 1);

            }

        }

        //get smallest value whilst more than three entries remain

        while (numberOfEntries.size() > 3) {

            //get biggest entries and remove them from the hashap
            int maximum = Collections.max(numberOfEntries.values());

            Set<String> keys = numberOfEntries.entrySet()
                    .stream()
                    .filter(entry -> Objects.equals(entry.getValue(), maximum))
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toSet());

            keys.forEach(numberOfEntries::remove);

        }


        int[] finalKeys = numberOfEntries.keySet()
                .stream()
                .mapToInt(Integer::parseInt)
                .toArray();

        System.out.println(Arrays.toString(finalKeys));

        int result = (finalKeys[0] * finalKeys[1] * finalKeys[2]);

        System.out.println(result);


        return result;
    }
}
