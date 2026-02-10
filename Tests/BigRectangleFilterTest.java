import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

class BigRectangleFilterTest {
    private BigRectangleFilter filter;
    @BeforeEach
    void setUp() {
        filter = new BigRectangleFilter();
    }

    @Test
    void accept() {

        Rectangle rect1 = new Rectangle(0, 0, 5, 3);  // perimeter = 16
        Rectangle rect2 = new Rectangle(0, 0, 4, 4);  // perimeter = 16
        Rectangle rect3 = new Rectangle(0, 0, 6, 2);  // perimeter = 16

        assertTrue(filter.accept(rect1));
        assertTrue(filter.accept(rect2));
        assertTrue(filter.accept(rect3));
    }
}