package decorators;

import component.Vehicle;

public class ZenithAT extends VehicleDecorator {
    
    public ZenithAT(Vehicle vehicle) {
        super(vehicle);
    }
    
    @Override
    public String getDescription() {
        return vehicle.getDescription() + " + Zenith AT";
    }
    
    @Override
    public double getPrice() {
        return vehicle.getPrice() + 7500000.0;
    }
    
    @Override
    public void showFeatures() {
        vehicle.showFeatures();
        System.out.println("\n--- ZENITH AT FEATURES ---");
        System.out.println("✓ Transmisión automática 4 velocidades");
        System.out.println("✓ Aire acondicionado automático");
        System.out.println("✓ Sistema de audio touchscreen 7\"");
        System.out.println("✓ Android Auto / Apple CarPlay");
        System.out.println("✓ Cámara de reversa");
        System.out.println("✓ Sensores de parqueo traseros");
        System.out.println("✓ Vidrios eléctricos 4 puertas");
        System.out.println("✓ Rines de aleación 14\"");
        System.out.println("✓ Luces LED diurnas");
        System.out.println("✓ Control de crucero");
        System.out.println("✓ Sistema Start/Stop");
    }
}