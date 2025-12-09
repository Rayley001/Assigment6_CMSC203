package circus;

import java.util.Objects;

public class Lion implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Lion(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println(name + " the lion prowls majestically!");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " roars loudly!");
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public boolean equals(Object obj) {

        // Check for reference equality
        if (this == obj)
            return true;

        // Check for null or mismatched class
        if (obj == null || getClass() != obj.getClass())
            return false;

        // Cast to Lion
        Lion other = (Lion) obj;

        // Compare all relevant fields
        return age == other.age &&
               Objects.equals(name, other.name) &&
               Objects.equals(species, other.species) &&
               Objects.equals(color, other.color);
    }

    @Override
    public String toString() {
        return String.format(
                "Lion[name=%s, age=%d, species=%s, color=%s]",
                name, age, species, color
        );
    }
}