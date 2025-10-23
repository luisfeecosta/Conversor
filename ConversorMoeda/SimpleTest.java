class ConversionResult {
    private String from, to;
    private double originalValue, convertedValue;
    
    public ConversionResult(String from, String to, double originalValue, double convertedValue) {
        this.from = from; this.to = to;
        this.originalValue = originalValue; this.convertedValue = convertedValue;
    }
    
    public double getConvertedValue() { return convertedValue; }
}

class SimpleConversor {
    public ConversionResult converterMoeda(String from, String to, double amount) {
        double rate = 1.0;
        if (from.equals("USD") && to.equals("BRL")) rate = 5.0;
        if (from.equals("BRL") && to.equals("USD")) rate = 0.2;
        return new ConversionResult(from, to, amount, amount * rate);
    }
    
    public ConversionResult converterTemperatura(String from, String to, double value) {
        double result = value;
        if (from.equals("C") && to.equals("F")) result = (value * 9.0/5.0) + 32;
        if (from.equals("F") && to.equals("C")) result = (value - 32) * 5.0/9.0;
        return new ConversionResult(from, to, value, result);
    }
}

public class SimpleTest {
    public static void main(String[] args) {
        SimpleConversor conversor = new SimpleConversor();
        
        System.out.println("=== Teste de Conversão ===");
        
        ConversionResult moeda = conversor.converterMoeda("USD", "BRL", 100);
        System.out.println("USD 100 -> BRL: " + moeda.getConvertedValue());
        
        ConversionResult temp = conversor.converterTemperatura("C", "F", 25);
        System.out.println("25°C -> °F: " + temp.getConvertedValue());
        
        System.out.println("Teste concluído!");
    }
}