import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AdditionTest {

	@Test
	void testAdd() {
        Addition obj = new Addition();
        assertEquals(4, obj.add(2, 2));
	}

}
