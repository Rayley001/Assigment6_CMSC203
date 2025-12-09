package circus;

import java.util.Objects;

public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println(name + " the dog runs around happily!");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof! Woof!");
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
    public Dog clone() {
        try {
            return (Dog) super.clone();
        } 
        catch (CloneNotSupportedException e) {
            // Should not happen because we implement Cloneable
            return new Dog(this.name, this.age, this.species, this.color);
        }
    }

    @Override
    public boolean equals(Object obj) {

        // Check for reference equality
        if (this == obj)
            return true;

        // Check for null or different type
        if (obj == null || getClass() != obj.getClass())
            return false;

        // Cast to Dog
        Dog other = (Dog) obj;

        // Compare relevant fields
        return age == other.age &&
               Objects.equals(name, other.name) &&
               Objects.equals(species, other.species) &&
               Objects.equals(color, other.color);
    }

    @Override
    public String toString() {
        return String.format(
                "Dog[name=%s, age=%d, species=%s, color=%s]",
                name, age, species, color
        );
    }
}
