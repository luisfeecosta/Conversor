package br.seuNome.ConversorMoedasUnidades;

public class ConversionResponse {
    private String from;
    private String to;
    private double originalValue;
    private double convertedValue;
    private String message;

    public ConversionResponse(String from, String to, double originalValue, double convertedValue) {
        this.from = from;
        this.to = to;
        this.originalValue = originalValue;
        this.convertedValue = convertedValue;
    }

    public ConversionResponse(String message) {
        this.message = message;
    }

    // Getters and Setters
    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }
    
    public String getTo() { return to; }
    public void setTo(String to) { this.to = to; }
    
    public double getOriginalValue() { return originalValue; }
    public void setOriginalValue(double originalValue) { this.originalValue = originalValue; }
    
    public double getConvertedValue() { return convertedValue; }
    public void setConvertedValue(double convertedValue) { this.convertedValue = convertedValue; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}