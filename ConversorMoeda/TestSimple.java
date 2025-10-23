public class TestSimple {
    public static void main(String[] args) {
        System.out.println("=== Teste de Conversão ===");
        
        // Teste direto sem packages
        double usdToBrl = 100 * 5.0;
        System.out.println("USD 100 -> BRL: " + usdToBrl);
        
        double celsiusToFahrenheit = (25 * 9.0/5.0) + 32;
        System.out.println("25°C -> °F: " + celsiusToFahrenheit);
        
        System.out.println("Teste concluído!");
    }
}