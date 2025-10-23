package br.seuNome.ConversorMoedasUnidades;

public class ConversorServiceSimple {

    public ConversionResponse converterMoeda(String from, String to, double amount) {
        double rate = getExchangeRate(from, to);
        double convertedAmount = amount * rate;
        return new ConversionResponse(from, to, amount, convertedAmount);
    }

    public ConversionResponse converterTemperatura(String from, String to, double value) {
        double convertedValue = convertTemperature(from, to, value);
        return new ConversionResponse(from, to, value, convertedValue);
    }

    private double getExchangeRate(String from, String to) {
        if (from.equals("USD") && to.equals("BRL")) return 5.0;
        if (from.equals("BRL") && to.equals("USD")) return 0.2;
        if (from.equals("EUR") && to.equals("BRL")) return 5.5;
        if (from.equals("BRL") && to.equals("EUR")) return 0.18;
        return 1.0;
    }

    private double convertTemperature(String from, String to, double value) {
        if (from.equals("C") && to.equals("F")) {
            return (value * 9.0/5.0) + 32;
        }
        if (from.equals("F") && to.equals("C")) {
            return (value - 32) * 5.0/9.0;
        }
        if (from.equals("C") && to.equals("K")) {
            return value + 273.15;
        }
        if (from.equals("K") && to.equals("C")) {
            return value - 273.15;
        }
        return value;
    }
}