package br.seuNome.ConversorMoedasUnidades;

public class ConversorController {

    private ConversorService conversorService;

    public ConversorController() {
        this.conversorService = new ConversorService();
    }

    public ConversionResponse converterMoeda(String from, String to, double amount) {
        return conversorService.converterMoeda(from, to, amount);
    }

    public ConversionResponse converterTemperatura(String from, String to, double value) {
        return conversorService.converterTemperatura(from, to, value);
    }
}