package com.drill.currencyexchangeapp.Service.imp;

import com.drill.currencyexchangeapp.Entity.Rate;
import com.drill.currencyexchangeapp.Repository.RateRepository;
import com.drill.currencyexchangeapp.Service.RateService;
import com.drill.currencyexchangeapp.dto.ExchangeRateApiResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Service
public class RateServiceImp implements RateService {
    private final RateRepository rateRepository;
    private final RestTemplate restTemplate;


    public RateServiceImp(RateRepository rateRepository) {
        this.rateRepository = rateRepository;
        this.restTemplate = new RestTemplate();
    }


    @Override
    public void updateExchangeRate(String url) {
        rateRepository.deleteAll();
        ExchangeRateApiResponse response = restTemplate.getForObject(url, ExchangeRateApiResponse.class);
        if (response != null && response.getConversion_rates() != null) {
            List<Rate> rates = new ArrayList<>();
            for (Map.Entry<String, Double> entry : response.getConversion_rates().entrySet()) {
                Rate rate = new Rate();
                rate.setCurrency(entry.getKey());
                rate.setRate(entry.getValue());
                rates.add(rate);
            }

            rateRepository.saveAll(rates);

        }
        else {
            throw new RuntimeException("Couldn't get rates from API");
        }
    }

    @Override
    public double getExchangeRate(String fromCurrency, String toCurrency) {
        Rate toCurrencyRate = rateRepository.findByName(toCurrency);
        System.out.println("toCurrencyRate = " + toCurrencyRate);
        Rate fromCurrencyRate = rateRepository.findByName(fromCurrency);
        if (toCurrencyRate == null && fromCurrencyRate == null) {
            throw new RuntimeException("No exchange rate found");
        }
        double dividendRate = toCurrencyRate.getRate();
        double divisorRate = fromCurrencyRate.getRate();
        return dividendRate / divisorRate;
    }

    @Override
    public double convertCurrency(String fromCurrency, String toCurrency, double amount){
        double rate = getExchangeRate(fromCurrency, toCurrency);
        return amount * rate;
    }



}
