package org.example;

import org.example.TestWordAutomaton.State;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestWordAutomatonTest {
    @ParameterizedTest
    @CsvSource({
            "'', START",
            "T, T",
            "E, START",
            "S, START",
            "X, START",
            "TT, T",
            "TE, TE",
            "TS, START",
            "TX, START",
            "TET, T",
            "TEE, START",
            "TES, TES",
            "TEX, START",
            "TEST, F",
            "TESE, START",
            "TESS, START",
            "TESX, START",
            "TESTT, F",
            "TESTE, F",
            "TESTS, F",
            "TESTX, F",
            "abcTESTabc, F",
            "abcTES, TES",
            "TESTTEST, F",
            "test, START",
            "TE ST, T",
            "' TEST ', F",
            "ТEST, T",
            "🙂TEST🙂, F"
    })
    void returnsFinalState(String input, State expected) {
        assertEquals(expected, TestWordAutomaton.recognize(input));
    }

    @ParameterizedTest
    @ValueSource(strings = {"TTEST", "TETEST", "abcTTTESTxyz", "abcTETETESTxyz"})
    void recognizesTestWhenAMismatchStartsAnotherMatch(String input) {
        assertEquals(State.F, TestWordAutomaton.recognize(input));
    }
}
