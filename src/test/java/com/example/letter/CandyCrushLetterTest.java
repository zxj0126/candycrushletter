package com.example.letter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CandyCrushLetterTest {

    @Test
    void crushLetter() {
        assertEquals("d", CandyCrushLetter.crushLetter("aabcccbbad"));
    }

    @Test
    void testCrushLetter() {
        assertEquals("d", CandyCrushLetter.crushLetter("abcccbad", CandyCrushLetter.replaceAble));
    }
}