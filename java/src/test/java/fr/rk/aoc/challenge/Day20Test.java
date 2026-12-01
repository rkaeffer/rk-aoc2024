package fr.rk.aoc.challenge;

import fr.rk.aoc.challenge.utils.FileUtils;
import lombok.extern.slf4j.Slf4j;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

@Slf4j
public class Day20Test {

    ArrayList<String> inputTest = new ArrayList<>(Arrays.asList(
            "r, wr, b, g, bwu, rb, gb, br",
            "",
            "brwrr",
            "bggr",
            "gbbr",
            "rrbgbr",
            "ubwu",
            "bwurrg",
            "brgr",
            "bbrgwb"
    ));

    @Test
    public void testMatch() {
        MatcherAssert.assertThat("Nb match is 6", Day20.nbPossibleArrangments(inputTest), Matchers.equalTo(6L));
    }

    @Test
    public void getFirstChallengeResult() {
        FileUtils.readInputFileAsList("input.txt", 20).ifPresent(lines -> log.info("The answer is {}", Day20.nbPossibleArrangments(lines)));
    }
}
