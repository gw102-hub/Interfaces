import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShortWordFilterTest {
    private ShortWordFilter filter;
    @BeforeEach
    void setUp() {
        filter = new ShortWordFilter();
    }

    @Test
    void accept() {
        assertTrue(filter.accept("cat"));
        assertTrue(filter.accept("dog"));
        assertTrue(filter.accept("test"));
        assertTrue(filter.accept("adam"));


        assertFalse(filter.accept("peter"));
        assertFalse(filter.accept("helli"));
    }
}