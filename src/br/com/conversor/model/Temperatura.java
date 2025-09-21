package br.com.conversor.model;

public class Temperatura {

    private double valorCelsius;

    private Temperatura(double valorCelsius) {
        this.valorCelsius = valorCelsius;
    }

    public double getCelsius() {
        return this.valorCelsius;
    }

    public double getFahrenheit() {
        return (this.valorCelsius * 9.0/5.0) + 32;
    }
    
    public double getKelvin() {
        return this.valorCelsius + 273.15;
    }

    public static Temperatura fromCelsius(double celsius) {
        return new Temperatura(celsius);
    }

    public static Temperatura fromFahrenheit(double fahrenheit) {
        double celsius = (fahrenheit - 32) * 5.0 / 9.0;
        return new Temperatura(celsius);
    }

    public static Temperatura fromKelvin(double kelvin) {
        double celsius = kelvin - 273.15;
        return new Temperatura(celsius);
    }
}
