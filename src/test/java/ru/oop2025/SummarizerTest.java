package ru.oop2025;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SummarizerTest {

    @Test
    public void testSum() {
        Summarizer summarizer = new Summarizer();

        Assertions.assertEquals(0, summarizer.sum(0, 0));
        Assertions.assertEquals(0, summarizer.sum(-1, 1));
        Assertions.assertEquals(4, summarizer.sum(2, 2));
    }

}