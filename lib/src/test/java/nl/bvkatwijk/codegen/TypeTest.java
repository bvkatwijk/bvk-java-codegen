package nl.bvkatwijk.codegen;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TypeTest {

    public static final Type A = Type.qualify("A");
    public static final Type AB = Type.qualify("a.B");

    @Test
    void a() {
        assertEquals("A", A.name());
        assertEquals("A", A.constant());
        assertEquals("A", A.qualified());
        assertEquals("import A;", A.importStatement());
        assertEquals("as", A.plural());
    }

    @Test
    void aB() {
        assertEquals("B", AB.name());
        assertEquals("B", AB.constant());
        assertEquals("a.B", AB.qualified());
        assertEquals("import a.B;", AB.importStatement());
        assertEquals("bs", AB.plural());
    }
}
