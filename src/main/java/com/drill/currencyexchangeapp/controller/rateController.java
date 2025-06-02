package com.drill.currencyexchangeapp.controller;

import com.drill.currencyexchangeapp.Service.RateService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@AllArgsConstructor
public class rateController {
    private RateService rateService;

    @GetMapping("/update-rates")
    public String updateRates() {
        String url = "https://v6.exchangerate-api.com/v6/8664deb102c00f93370a3f9f/latest/USD";
        rateService.updateExchangeRate(url);

        return "Exchange rates updated!";
    }

    @GetMapping("/get-rates")
    public String retrieveRates(@RequestBody List<String> params) {
        String fromCurrency = params.get(0);
        String toCurrency = params.get(1);
        double rate = rateService.getExchangeRate(fromCurrency, toCurrency);

        return "Exchange rate from " + fromCurrency + " to " + toCurrency + " is " + rate;

    }

    @GetMapping("/convert")
    public String convertRate(@RequestBody List<String> params) {
        String fromCurrency = params.get(0);
        String toCurrency = params.get(1);
        double amount = Double.parseDouble(params.get(2));
        double convertedAmount = rateService.convertCurrency(fromCurrency, toCurrency, amount);

        return amount + " " + fromCurrency + " equals to " + convertedAmount + " "+ toCurrency;
    }
}
