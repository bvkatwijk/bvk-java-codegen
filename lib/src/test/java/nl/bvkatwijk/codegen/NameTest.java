package nl.bvkatwijk.codegen;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NameTest {
    @Test
    void capitalize() {
        assertEquals("A", Name.capitalize("a"));
    }

    @Test
    void uncapitalize() {
        assertEquals("a", Name.uncapitalize("A"));
    }
}