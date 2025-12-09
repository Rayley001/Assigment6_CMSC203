package circus;

import java.util.Objects;

public class Horse implements Animal {
	
	//instance variables
	private String name;
    private int age;
    private String species;
    private String color;
    
    //constructor
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println(name + " the horse gallops gracefully!");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " neighs loudly!");
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }
    
    public String getSpecies() {
        return species;
    }

    public String getColor() {
        return color;
    }

    @Override
    public boolean equals(Object obj) {
        
        // Check for reference equality
        if (this == obj)
            return true;

        // Check for null or mismatched class
        if (obj == null || getClass() != obj.getClass())
            return false;

        // Cast to Horse
        Horse other = (Horse) obj;

        // Compare logical fields
        return age == other.age &&
               Objects.equals(name, other.name) &&
               Objects.equals(species, other.species) &&
               Objects.equals(color, other.color);
    }

    @Override
    public String toString() {
        return String.format(
                "Horse[name=%s, age=%d, species=%s, color=%s]",
                name, age, species, color
        );
    }
}