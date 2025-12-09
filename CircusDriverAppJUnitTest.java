package circus;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {
    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    //testAddBird() 

    void testAddBird() {
        Bird bird = new Bird("Sky", 2, "Parrot", "Green");
        circus.addAnimal(bird);
        List<Animal> animals = circus.getAnimals();

        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Bird);
        assertEquals("Sky", animals.get(0).getName());
    }
    
    @Test
    //testDisplayAnimals() 

    void testDisplayAnimals() {
        circus.addAnimal(new Dog("Max", 5, "Beagle", "White"));
        circus.addAnimal(new Bird("Kiwi", 1, "Parakeet", "Yellow"));

        List<Animal> animals = circus.getAnimals();
        assertEquals(2, animals.size());
    }
 
    
    @Test
    //testSortAnimalsByAge() 
    
    void testSortAnimalsByAge() {
        circus.addAnimal(new Dog("Rex", 5, "Bulldog", "Brown"));
        circus.addAnimal(new Dog("Max", 2, "Beagle", "White"));
        circus.addAnimal(new Dog("Luna", 8, "Husky", "Gray"));

        circus.sortAnimalsByAge();
        List<Animal> animals = circus.getAnimals();

        assertEquals("Max", animals.get(0).getName());
        assertEquals("Rex", animals.get(1).getName());
        assertEquals("Luna", animals.get(2).getName());
    }

    @Test
    //testSortAnimalsByName()

    void testSortAnimalsByName() {
        circus.addAnimal(new Dog("Charlie", 3, "Lab", "Black"));
        circus.addAnimal(new Dog("Bella", 4, "Poodle", "White"));
        circus.addAnimal(new Dog("Alex", 2, "Beagle", "Brown"));

        circus.sortAnimalsByName();
        List<Animal> animals = circus.getAnimals();

        assertEquals("Alex", animals.get(0).getName());
        assertEquals("Bella", animals.get(1).getName());
        assertEquals("Charlie", animals.get(2).getName());
    }

    
    @Test
    //testSearchAnimalByName() 

    void testSearchAnimalByName() {
        Dog dog = new Dog("Buddy", 3, "Retriever", "Gold");
        circus.addAnimal(dog);

        Animal found = circus.searchAnimalByName("Buddy");

        assertNotNull(found);
        assertEquals("Buddy", found.getName());
    }
    
     @Test
    //testAddAndDisplayTickets() 
     
     void testAddAndDisplayTickets() {
    	    Ticket ticket = new Ticket("monday", 20, 10);
    	    circus.addTicket(ticket);

    	    List<Ticket> tickets = circus.getTickets();
    	    assertEquals(1, tickets.size());
    	    Ticket saved = tickets.get(0);
    	    assertNotNull(saved);
    	    assertEquals("monday", saved.getDayOfWeek().toLowerCase());
    	    double expectedPrice = 20 * 0.90 * 0.90;

    	    assertEquals(expectedPrice, saved.calculatePrice(), 0.001); 
 
    	}
 }

