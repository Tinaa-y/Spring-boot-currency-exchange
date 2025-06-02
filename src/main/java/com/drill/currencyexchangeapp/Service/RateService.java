package com.drill.currencyexchangeapp.Service;

public interface RateService {
    void updateExchangeRate(String url);

    double getExchangeRate(String fromCurrency, String toCurrency);

    double convertCurrency(String fromCurrency, String toCurrency, double amount);

}
