package circus;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
    void setUp() {
        office = new TicketingOffice("Yellow", 40.0, 20.0);
    }

    @Test
    void testConstructor() {
        assertEquals("Yellow", office.getColor(), "Initial color is incorrect.");
        assertEquals(40.0, office.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(20.0, office.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Ticketing Office", office.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
    void testSetSize() {
        office.setSize(60.0, 30.0);

        assertEquals(60.0, office.getLength(), 0.001, "Length not updated correctly.");
        assertEquals(30.0, office.getWidth(), 0.001, "Width not updated correctly.");
    }

    @Test
    void testSetColor() {
        office.setColor("Green");

        assertEquals("Green", office.getColor(), "Color not updated correctly.");
    }

    @Test
    void testSetBuildingType() {
        office.setBuildingType("Main Ticket Center");

        assertEquals("Main Ticket Center", office.getBuildingType(), "Building type not updated correctly.");
    }

    @Test
    void testToString() {
        String result = office.toString();

        assertTrue(result.contains("Yellow"), "toString should contain color.");
        assertTrue(result.contains("40.0"), "toString should contain length.");
        assertTrue(result.contains("20.0"), "toString should contain width.");
        assertTrue(result.toLowerCase().contains("ticketing"), "toString should mention the building type.");
    }
}