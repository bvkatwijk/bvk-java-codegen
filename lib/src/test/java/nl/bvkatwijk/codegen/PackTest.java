package nl.bvkatwijk.codegen;

import io.vavr.collection.List;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PackTest {
    @Nested
    class OfTest {
        @Test
        void dot() {
            assertEquals(new Pack(List.of("a", "b")), Pack.of("a.b"));
        }

        @Test
        void slash() {
            assertEquals(new Pack(List.of("a", "b")), Pack.of("a/b"));
        }
    }

    @Test
    void ab() {
        assertEquals("a.b", new Pack(List.of("a", "b")).format());
    }

}