package com.adventofcode2026.Day2;

import java.util.ArrayList;

import com.Aoc;

public class Day2 extends Aoc {

    protected Day2(String day, String inputFile) {
        super(day, inputFile);
    }

    public static void main(String[] args) {
        new Day2("2", "input");
    }

    @Override
    protected String part1(ArrayList<String> input) {
        String program = "roygbv";
        int position = 0;
        int distance = 0;
        for (char waypoint : input.get(0).toCharArray()) {
            int next = program.indexOf(waypoint);
            int steps = (next - position + program.length()) % program.length();
            distance += steps == 0 ? program.length() : steps;
            position = next;
        }
        return String.valueOf(distance);
    }

    @Override
    protected String part2(ArrayList<String> input) {
        return String.valueOf("");
    }
}
