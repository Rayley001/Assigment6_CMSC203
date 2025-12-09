package circus;

public class Ticket {
    private double basePrice;
    private String dayOfWeek;
    private int age;

    public Ticket(String dayOfWeek, double basePrice, int age) {
        this.basePrice = basePrice;
        this.age = age;
        this.dayOfWeek = dayOfWeek.toLowerCase();
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }
    
    // Calculate ticket price based on day of week and age
    
    public double calculatePrice() {
        double finalPrice = basePrice;
    
        // Apply discounts for weekdays
        
        if (dayOfWeek.equals("monday") ||
                dayOfWeek.equals("tuesday") ||
                dayOfWeek.equals("wednesday") ||
                dayOfWeek.equals("thursday") ||
                dayOfWeek.equals("friday")) {
                
                finalPrice *= 0.90; // 10% discount
            }
        
        // Apply age-based discounts
        
        if (age < 12) {                   // Child
            finalPrice *= 0.90;           // 10% off
        } else if (age > 65) {            // Senior
            finalPrice *= 0.95;           // 5% off
        }
        return finalPrice;
    }

    // Display the ticket details
    public void displayTicketDetails() {
        System.out.printf("Ticket Details: [Age: %d, Day: %s, Price: $%.2f]%n",
                          age, dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), calculatePrice());
    }

    @Override
    public String toString() {
        return String.format("Ticket [Day: %s, Age: %d, Price: $%.2f]",
                             dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), 
                             age, calculatePrice());
    }
}
