package decorators;

import component.Vehicle;

public abstract class VehicleDecorator implements Vehicle {
    protected Vehicle vehicle;
    
    public VehicleDecorator(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
    
    @Override
    public String getDescription() {
        return vehicle.getDescription();
    }
    
    @Override
    public double getPrice() {
        return vehicle.getPrice();
    }
    
    @Override
    public void showFeatures() {
        vehicle.showFeatures();
    }
}