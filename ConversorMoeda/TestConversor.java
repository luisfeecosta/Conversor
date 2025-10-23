package br.seuNome.ConversorMoedasUnidades;

public class TestConversor {
    public static void main(String[] args) {
        // Teste básico sem Spring Boot
        ConversorServiceSimple service = new ConversorServiceSimple();
        
        System.out.println("=== Teste de Conversão de Moedas ===");
        ConversionResponse moedaResult = service.converterMoeda("USD", "BRL", 100);
        System.out.println("USD 100 -> BRL: " + moedaResult.getConvertedValue());
        
        ConversionResponse moedaResult2 = service.converterMoeda("BRL", "USD", 500);
        System.out.println("BRL 500 -> USD: " + moedaResult2.getConvertedValue());
        
        System.out.println("\n=== Teste de Conversão de Temperatura ===");
        ConversionResponse tempResult = service.converterTemperatura("C", "F", 25);
        System.out.println("25°C -> °F: " + tempResult.getConvertedValue());
        
        ConversionResponse tempResult2 = service.converterTemperatura("F", "C", 77);
        System.out.println("77°F -> °C: " + tempResult2.getConvertedValue());
        
        System.out.println("\nTestes concluídos com sucesso!");
    }
}