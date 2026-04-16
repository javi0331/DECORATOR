package concrete;

import component.Vehicle;

public class KiaPicanto implements Vehicle {
    
    @Override
    public String getDescription() {
        return "Kia Picanto Base";
    }
    
    @Override
    public double getPrice() {
        return 45000000.0; // Precio base en COP
    }
    
    @Override
    public void showFeatures() {
        System.out.println("\n=== KIA PICANTO BASE ===");
        System.out.println("Motor: 1.0L 3 cilindros");
        System.out.println("Potencia: 67 HP");
        System.out.println("Frenos ABS");
        System.out.println("Bolsas de aire frontales");
    }
}