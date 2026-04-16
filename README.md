# Patrón Decorator - Kia Picanto Versions

Sistema de configuración de vehículos Kia Picanto usando el patrón de diseño Decorator para agregar características dinámicamente.

## 📋 Descripción

El Kia Picanto viene en cuatro versiones principales, cada una con diferentes niveles de equipamiento. Este sistema utiliza el **patrón Decorator** para agregar características de manera dinámica sin modificar la clase base del vehículo.

## 💾 Diagrama UML
```mermaid
classDiagram class Vehicle { <<interface>> +getDescription() String +getPrice() double +showFeatures() void } class KiaPicanto { +getDescription() String +getPrice() double +showFeatures() void } Vehicle <|.. KiaPicanto class VehicleDecorator { <<abstract>> #vehicle: Vehicle +VehicleDecorator(vehicle: Vehicle) +getDescription() String +getPrice() double +showFeatures() void } Vehicle <|.. VehicleDecorator class VibrantMT { +VibrantMT(vehicle: Vehicle) +getDescription() String +getPrice() double +showFeatures() void } class ZenithMT { +ZenithMT(vehicle: Vehicle) +getDescription() String +getPrice() double +showFeatures() void } class ZenithAT { +ZenithAT(vehicle: Vehicle) +getDescription() String +getPrice() double +showFeatures() void } class GTLineAT { +GTLineAT(vehicle: Vehicle) +getDescription() String +getPrice() double +showFeatures() void } VehicleDecorator <|-- VibrantMT VehicleDecorator <|-- ZenithMT VehicleDecorator <|-- ZenithAT VehicleDecorator <|-- GTLineAT VehicleDecorator --> Vehicle
```

## 🚗 Versiones Disponibles

### 1. **Vibrant MT** - $47,500,000 COP
Versión entrada con equipamiento esencial
- Transmisión manual 5 velocidades
- Aire acondicionado
- Radio AM/FM con USB
- Dirección asistida eléctrica

### 2. **Zenith MT** - $50,000,000 COP
Versión intermedia con más tecnología
- Transmisión manual 5 velocidades
- Sistema touchscreen 7"
- Cámara de reversa
- Android Auto / Apple CarPlay
- Rines de aleación 14"

### 3. **Zenith AT** - $52,500,000 COP
Versión Zenith con transmisión automática
- Transmisión automática 4 velocidades
- Control de crucero
- Sistema Start/Stop
- Todas las características de Zenith MT

### 4. **GT Line AT** - $55,000,000 COP
Versión deportiva tope de gama
- Motor 1.2L mejorado (84 HP)
- Transmisión automática
- Cámara 360°
- Techo panorámico
- Tapicería deportiva GT
- Faros LED completos

## 🎯 Patrón Decorator Aplicado

### Componentes
Vehicle (Interface)
├── KiaPicanto (ConcreteComponent)
└── VehicleDecorator (Decorator)
├── VibrantMT
├── ZenithMT
├── ZenithAT
└── GTLineAT

### Estructura del Proyecto
src/
├── component/
│   └── Vehicle.java           # Interface base
├── concrete/
│   └── KiaPicanto.java       # Componente concreto
├── decorator/
│   └── VehicleDecorator.java # Decorador abstracto
├── decorators/
│   ├── VibrantMT.java        # Versión Vibrant
│   ├── ZenithMT.java         # Versión Zenith manual
│   ├── ZenithAT.java         # Versión Zenith automática
│   └── GTLineAT.java         # Versión GT Line
└── Main.java                 # Punto de entrada

## 🚀 Cómo ejecutar

### Compilar

```bash
javac -d bin src/**/*.java src/*.java
```

### Ejecutar

```bash
java -cp bin Main
```

## 📊 Salida Esperada
╔════════════════════════════════════════════════════════════╗
║        DECORATOR PATTERN - KIA PICANTO VERSIONS           ║
╚════════════════════════════════════════════════════════════╝
████████████████████████████████████████████████████████████
VERSION 1: VIBRANT MT
████████████████████████████████████████████████████████████
=== KIA PICANTO BASE ===
Motor: 1.0L 3 cilindros
Potencia: 67 HP
Frenos ABS
Bolsas de aire frontales
--- VIBRANT MT FEATURES ---
✓ Transmisión manual 5 velocidades
✓ Aire acondicionado
✓ Radio AM/FM con USB
✓ Dirección asistida eléctrica
✓ Espejos eléctricos
✓ Vidrios eléctricos delanteros
────────────────────────────────────────────────────────────
MODELO: Kia Picanto Base + Vibrant MT
PRECIO: $47.500.000,00
────────────────────────────────────────────────────────────

## 🎓 Conceptos Clave

### Component (Vehicle)

Interface que define el contrato para todos los vehículos:
- `getDescription()`: Descripción del vehículo
- `getPrice()`: Precio total
- `showFeatures()`: Mostrar características

### ConcreteComponent (KiaPicanto)

Implementación base del vehículo con características mínimas.

### Decorator (VehicleDecorator)

Clase abstracta que envuelve un `Vehicle` y permite agregar funcionalidades.

### ConcreteDecorators

Cada versión del Picanto es un decorador que agrega características específicas:

```java
Vehicle gtLine = new GTLineAT(new KiaPicanto());
```

## ✨ Ventajas del Patrón Decorator

### Sin Patrón (Antes)

```java
class PicantoVibrant { }
class PicantoZenithMT { }
class PicantoZenithAT { }
class PicantoGTLine { }
```

❌ Duplicación de código  
❌ Difícil de extender  
❌ Jerarquía rígida  

### Con Patrón (Después)

```java
Vehicle vehicle = new GTLineAT(new KiaPicanto());
```

✅ Composición sobre herencia  
✅ Fácil agregar nuevas versiones  
✅ Combinaciones flexibles  

## 🔧 Extensibilidad

### Agregar Nueva Versión (Dream Edition)

```java
public class DreamEdition extends VehicleDecorator {
    
    public DreamEdition(Vehicle vehicle) {
        super(vehicle);
    }
    
    @Override
    public double getPrice() {
        return vehicle.getPrice() + 15000000.0;
    }
    
    @Override
    public void showFeatures() {
        vehicle.showFeatures();
        System.out.println("\n--- DREAM EDITION FEATURES ---");
        System.out.println("✓ Motor turbo 1.4L");
        System.out.println("✓ Sistema de sonido Bose");
        System.out.println("✓ Asientos de cuero premium");
    }
}
```

## 📚 Comparación de Precios

| Versión | Precio Base | Incremento | Precio Final |
|---------|-------------|------------|--------------|
| Base | $45,000,000 | - | $45,000,000 |
| Vibrant MT | $45,000,000 | +$2,500,000 | $47,500,000 |
| Zenith MT | $45,000,000 | +$5,000,000 | $50,000,000 |
| Zenith AT | $45,000,000 | +$7,500,000 | $52,500,000 |
| GT Line AT | $45,000,000 | +$10,000,000 | $55,000,000 |

## 👨‍💻 Autor

**Javier Rodríguez**  
Código: 20231020172  
Universidad Distrital Francisco José de Caldas  
Modelos de Programación

## 📖 Referencias

- Gamma, E. et al. (1994). *Design Patterns: Elements of Reusable Object-Oriented Software*