package circus;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
	//testSetSize()
    
    void testSetSize() {
        arena.setSize(200.0, 120.0);

        assertEquals(200.0, arena.getLength(), 0.001, "Length was not updated correctly.");
        assertEquals(120.0, arena.getWidth(), 0.001, "Width was not updated correctly.");
    }

    @Test
	//testSetColor()
    
    void testSetColor() {
        arena.setColor("Red");

        assertEquals("Red", arena.getColor(), "Color was not updated correctly.");
    }

    @Test
	//testSetBuildingType()

    void testSetBuildingType() {
        arena.setBuildingType("Performance Arena");

        assertEquals("Performance Arena", arena.getBuildingType(), "Building type was not updated correctly.");
    }
      
    @Test
	//testToString()

    void testToString() {
        String result = arena.toString();

        assertTrue(result.contains("Blue"), "toString should contain color.");
        assertTrue(result.contains("100.0"), "toString should contain length.");
        assertTrue(result.contains("50.0"), "toString should contain width.");
        assertTrue(result.toLowerCase().contains("arena"), "toString should mention the building type.");
    }
    
}
