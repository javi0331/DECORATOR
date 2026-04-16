import component.Vehicle;
import concrete.KiaPicanto;
import decorators.*;
import java.text.NumberFormat;
import java.util.Locale;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║        DECORATOR PATTERN - KIA PICANTO VERSIONS           ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
        
        // VERSION 1: VIBRANT MT
        System.out.println("█".repeat(60));
        System.out.println("VERSION 1: VIBRANT MT");
        System.out.println("█".repeat(60));
        
        Vehicle vibrant = new VibrantMT(new KiaPicanto());
        vibrant.showFeatures();
        System.out.println("\n" + "─".repeat(60));
        System.out.println("MODELO: " + vibrant.getDescription());
        System.out.println("PRECIO: " + currencyFormat.format(vibrant.getPrice()));
        System.out.println("─".repeat(60));
        
        pause(1500);
        
        // VERSION 2: ZENITH MT
        System.out.println("\n\n" + "█".repeat(60));
        System.out.println("VERSION 2: ZENITH MT");
        System.out.println("█".repeat(60));
        
        Vehicle zenithMT = new ZenithMT(new KiaPicanto());
        zenithMT.showFeatures();
        System.out.println("\n" + "─".repeat(60));
        System.out.println("MODELO: " + zenithMT.getDescription());
        System.out.println("PRECIO: " + currencyFormat.format(zenithMT.getPrice()));
        System.out.println("─".repeat(60));
        
        pause(1500);
        
        // VERSION 3: ZENITH AT
        System.out.println("\n\n" + "█".repeat(60));
        System.out.println("VERSION 3: ZENITH AT");
        System.out.println("█".repeat(60));
        
        Vehicle zenithAT = new ZenithAT(new KiaPicanto());
        zenithAT.showFeatures();
        System.out.println("\n" + "─".repeat(60));
        System.out.println("MODELO: " + zenithAT.getDescription());
        System.out.println("PRECIO: " + currencyFormat.format(zenithAT.getPrice()));
        System.out.println("─".repeat(60));
        
        pause(1500);
        
        // VERSION 4: GT LINE AT
        System.out.println("\n\n" + "█".repeat(60));
        System.out.println("VERSION 4: GT LINE AT (TOP OF THE LINE)");
        System.out.println("█".repeat(60));
        
        Vehicle gtLine = new GTLineAT(new KiaPicanto());
        gtLine.showFeatures();
        System.out.println("\n" + "─".repeat(60));
        System.out.println("MODELO: " + gtLine.getDescription());
        System.out.println("PRECIO: " + currencyFormat.format(gtLine.getPrice()));
        System.out.println("─".repeat(60));
        
        pause(1500);
        
        // PRICE COMPARISON
        System.out.println("\n\n" + "═".repeat(60));
        System.out.println("PRICE COMPARISON TABLE");
        System.out.println("═".repeat(60));
        System.out.printf("%-30s %30s\n", "VERSION", "PRICE");
        System.out.println("─".repeat(60));
        System.out.printf("%-30s %30s\n", "Base", currencyFormat.format(new KiaPicanto().getPrice()));
        System.out.printf("%-30s %30s\n", "Vibrant MT", currencyFormat.format(vibrant.getPrice()));
        System.out.printf("%-30s %30s\n", "Zenith MT", currencyFormat.format(zenithMT.getPrice()));
        System.out.printf("%-30s %30s\n", "Zenith AT", currencyFormat.format(zenithAT.getPrice()));
        System.out.printf("%-30s %30s\n", "GT Line AT", currencyFormat.format(gtLine.getPrice()));
        System.out.println("═".repeat(60));
        
        System.out.println("\n" + "═".repeat(60));
        System.out.println("SIMULATION COMPLETE - Decorator pattern adds features dynamically!");
        System.out.println("═".repeat(60));
    }
    
    private static void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}