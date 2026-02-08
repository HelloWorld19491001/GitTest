package com.bigdata;

        import org.junit.Test;
        import static org.junit.Assert.*;
        import java.util.Map;

public class StringProcessorTest {
    @Test
    public void testReverseString() {
        StringProcessor sp = new StringProcessor();
        assertEquals("olleh", sp.reverseString("hello"));
        assertEquals("", sp.reverseString(""));
        assertEquals("a", sp.reverseString("a"));
    }

    @Test
    public void testCountCharacterFrequency() {
        StringProcessor sp = new StringProcessor();
        Map<Character, Integer> freq = sp.countCharacterFrequency("character");
        assertEquals(2, freq.get('c').intValue());
        assertEquals(2, freq.get('a').intValue());
        assertEquals(1, freq.get('h').intValue());
        assertEquals(2, freq.get('r').intValue());
    }
}