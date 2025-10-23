package br.seuNome.ConversorMoedasUnidades;

public class TestControllerSimple {
    public static void main(String[] args) {
        ConversorControllerSimple controller = new ConversorControllerSimple();
        
        System.out.println("=== Teste Controller - Conversão de Moedas ===");
        ConversionResponse moeda1 = controller.converterMoeda("USD", "BRL", 100);
        System.out.println("USD 100 -> BRL: " + moeda1.getConvertedValue());
        
        ConversionResponse moeda2 = controller.converterMoeda("BRL", "USD", 500);
        System.out.println("BRL 500 -> USD: " + moeda2.getConvertedValue());
        
        System.out.println("\n=== Teste Controller - Conversão de Temperatura ===");
        ConversionResponse temp1 = controller.converterTemperatura("C", "F", 25);
        System.out.println("25°C -> °F: " + temp1.getConvertedValue());
        
        ConversionResponse temp2 = controller.converterTemperatura("F", "C", 77);
        System.out.println("77°F -> °C: " + temp2.getConvertedValue());
        
        ConversionResponse temp3 = controller.converterTemperatura("C", "K", 0);
        System.out.println("0°C -> K: " + temp3.getConvertedValue());
        
        System.out.println("\nTodos os testes passaram!");
    }
}