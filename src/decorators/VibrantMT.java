package decorators;

import component.Vehicle;
import decorators.VehicleDecorator;

public class VibrantMT extends VehicleDecorator {
    
    public VibrantMT(Vehicle vehicle) {
        super(vehicle);
    }
    
    @Override
    public String getDescription() {
        return vehicle.getDescription() + " + Vibrant MT";
    }
    
    @Override
    public double getPrice() {
        return vehicle.getPrice() + 2500000.0;
    }
    
    @Override
    public void showFeatures() {
        vehicle.showFeatures();
        System.out.println("\n--- VIBRANT MT FEATURES ---");
        System.out.println("✓ Transmisión manual 5 velocidades");
        System.out.println("✓ Aire acondicionado");
        System.out.println("✓ Radio AM/FM con USB");
        System.out.println("✓ Dirección asistida eléctrica");
        System.out.println("✓ Espejos eléctricos");
        System.out.println("✓ Vidrios eléctricos delanteros");
    }
}