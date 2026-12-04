package aoc.day02;

import aoc.Runner;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day02Test {
    private final Day02 day = new Day02();

    @Test
    void sameColourIsALoop() {
        assertEquals(6, day.getDistanceBetweenTwo("r", "r"));
    }

    @Test
    void nextColourIsOne() {
        assertEquals(1, day.getDistanceBetweenTwo("r", "o"));
    }

    @Test
    void wrapsAround() {
        assertEquals(1, day.getDistanceBetweenTwo("v", "r"));
    }

    @Test
    void randomExample()  {
        assertEquals(2, day.getDistanceBetweenTwo("y", "b"));
    }

    @Test
    void rearrangedOne()   {
        assertEquals("rvvvbg", day.rearrangeForDistance("vrvbvg"));
    }
    @Test
    void rearrangedTwo()   {
        assertEquals(55, day.rearrangeAndCalculate("groovyyoyo"));
    }


}
