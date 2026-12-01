package com.adventofcode2026.Day1;

import java.security.KeyStore.Entry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.sql.rowset.spi.SyncResolver;

import com.Aoc;

public class Day1 extends Aoc {
    protected Day1(String day, String inputFile) {
        super(day, inputFile);
    }

    public static void main(String[] args) {
        new Day1("1", "input");
    }

    @Override
    protected String part1(ArrayList<String> input) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < input.size(); i++) {
            if (map.containsKey(Integer.valueOf(input.get(i)))) {
                map.put(Integer.valueOf(input.get(i)), map.get(Integer.valueOf(input.get(i))) + 1);
            } else {
                map.put(Integer.valueOf(input.get(i)), 0);
            }
        }
        List<Integer> resList = map.entrySet().stream()
                .sorted((k1, k2) -> k2.getValue().compareTo(k1.getValue())).limit(3).map(Map.Entry::getKey)
                .collect(Collectors.toList());
        return String.valueOf(resList.stream().reduce(1, (v1, v2) -> v1 * v2));
    }

    @Override
    protected String part2(ArrayList<String> input) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < input.size(); i++) {
            if (map.containsKey(Integer.valueOf(input.get(i)))) {
                map.put(Integer.valueOf(input.get(i)), map.get(Integer.valueOf(input.get(i))) + 1);
            } else {
                map.put(Integer.valueOf(input.get(i)), 0);
            }
        }
        List<Integer> resList = map.entrySet().stream()
                .sorted((k1, k2) -> k1.getValue().compareTo(k2.getValue())).limit(3).map(Map.Entry::getKey)
                .collect(Collectors.toList());
        return String.valueOf(resList.stream().reduce(1, (v1, v2) -> v1 * v2));
    }
}
