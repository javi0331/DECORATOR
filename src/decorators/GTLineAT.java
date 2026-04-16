package decorators;

import component.Vehicle;
import decorators.VehicleDecorator;

public class GTLineAT extends VehicleDecorator {
    
    public GTLineAT(Vehicle vehicle) {
        super(vehicle);
    }
    
    @Override
    public String getDescription() {
        return vehicle.getDescription() + " + GT Line AT";
    }
    
    @Override
    public double getPrice() {
        return vehicle.getPrice() + 10000000.0;
    }
    
    @Override
    public void showFeatures() {
        vehicle.showFeatures();
        System.out.println("\n--- GT LINE AT FEATURES ---");
        System.out.println("✓ Motor 1.2L 4 cilindros (84 HP)");
        System.out.println("✓ Transmisión automática 4 velocidades");
        System.out.println("✓ Aire acondicionado automático dual");
        System.out.println("✓ Sistema de audio premium touchscreen 8\"");
        System.out.println("✓ Android Auto / Apple CarPlay inalámbrico");
        System.out.println("✓ Cámara 360° con vista panorámica");
        System.out.println("✓ Sensores de parqueo delanteros y traseros");
        System.out.println("✓ Rines deportivos de aleación 15\"");
        System.out.println("✓ Faros LED completos");
        System.out.println("✓ Tapicería deportiva GT");
        System.out.println("✓ Volante deportivo forrado en cuero");
        System.out.println("✓ Sistema de seguridad avanzado");
        System.out.println("✓ Control de estabilidad ESP");
        System.out.println("✓ Asistente de arranque en pendiente");
        System.out.println("✓ Techo panorámico");
    }
}