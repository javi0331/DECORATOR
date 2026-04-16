package decorators;

import component.Vehicle;

public class ZenithMT extends VehicleDecorator {
    
    public ZenithMT(Vehicle vehicle) {
        super(vehicle);
    }
    
    @Override
    public String getDescription() {
        return vehicle.getDescription() + " + Zenith MT";
    }
    
    @Override
    public double getPrice() {
        return vehicle.getPrice() + 5000000.0;
    }
    
    @Override
    public void showFeatures() {
        vehicle.showFeatures();
        System.out.println("\n--- ZENITH MT FEATURES ---");
        System.out.println("✓ Transmisión manual 5 velocidades");
        System.out.println("✓ Aire acondicionado automático");
        System.out.println("✓ Sistema de audio touchscreen 7\"");
        System.out.println("✓ Android Auto / Apple CarPlay");
        System.out.println("✓ Cámara de reversa");
        System.out.println("✓ Sensores de parqueo traseros");
        System.out.println("✓ Vidrios eléctricos 4 puertas");
        System.out.println("✓ Rines de aleación 14\"");
        System.out.println("✓ Luces LED diurnas");
    }
}