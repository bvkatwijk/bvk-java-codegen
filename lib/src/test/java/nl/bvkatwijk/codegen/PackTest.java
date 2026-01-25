package nl.bvkatwijk.codegen;

import io.vavr.collection.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PackTest {
    @Test
    void ab() {
        assertEquals("a.b", new Pack(List.of("a", "b")).format());
    }

}