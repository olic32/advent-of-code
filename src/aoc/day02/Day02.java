package aoc.day02;

import aoc.Day;
import aoc.Runner;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Day02 implements Day {
    public static void main(String[] args) {
        Runner.run(new Day02(), args);
    }

    private List<String> waypoints;

    public Day02() {

        this.waypoints = List.of("r","o","y","g","b","v");

    }

    @Override
    public Object part1(String input) {

        return getTotalDistance(input);

    }

    @Override
    public Object part2(String input) {

        return rearrangeAndCalculate(input);

    }

    public int rearrangeAndCalculate(String input) {
        String rearrangedInput = rearrangeForDistance(input);

        return getTotalDistance(rearrangedInput);
    }

    public int getDistanceBetweenTwo(String a, String b) {

        //can safely return 6if they are the same letter
        if (Objects.equals(a, b)) {

            return 6;
        }

        //get the index of both
        int indexA = waypoints.indexOf(a);
        int indexB = waypoints.indexOf(b);


        //minues b from a and add 6 - remainder off 6 is the distance
        //initially tried to do this with a for loop iterating throuh the list

        return (indexB - indexA + 6) % 6;
    }

    public int getTotalDistance(String input) {
        int finalDistance = 0;

        String[] inputCharacters = input.strip().split("");

        // the robot starts at RED which i may or may not have not noticed for a whie and gotten stuck
        String current = "r";

        for (String next : inputCharacters) {

            finalDistance += getDistanceBetweenTwo(current, next);
            current = next;
        }

        //get distance between any two characters


        //for each pair (this and the next) - get the distance

        //add to the end

        return finalDistance;
    }

    public String rearrangeForDistance(String input) {

        List<String> charList = new ArrayList<>(List.of(input.strip().split("")));

        String current = "r";

        for (int i = 0; i < charList.size(); i ++) {
            var currentHighest = 0;
            var foundIndex = i;


            for (int j = i; j < charList.size(); j++ ) {

                var thisDistance = getDistanceBetweenTwo(current, charList.get(j));

                if (thisDistance > currentHighest) {
                    currentHighest = thisDistance;
                    foundIndex = j;
                }

            }



            var movedElement = charList.remove(foundIndex);
            charList.add(i, movedElement);
            current = movedElement;
        }
        return String.join("", charList);
    }
}


