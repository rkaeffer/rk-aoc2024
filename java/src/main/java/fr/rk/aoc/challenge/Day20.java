package fr.rk.aoc.challenge;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public final class Day20 {

    public static long nbPossibleArrangments(List<String> input) {
        String towels = Arrays.stream(input.get(0).split(",")).map(String::trim).collect(Collectors.joining("|"));

        Pattern p = Pattern.compile("^(" + towels + ")+$");

        long match = 0l;
        long possibilities;
        for(int i=2; i<input.size(); i++) {
            Matcher m = p.matcher(input.get(i));
            while(m.find()) {
                match++;
            }
        }
        return match;
    }
}
