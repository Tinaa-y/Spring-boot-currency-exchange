package com.drill.currencyexchangeapp.Service;

import com.drill.currencyexchangeapp.Entity.Rate;
import com.drill.currencyexchangeapp.Repository.RateRepository;
import com.drill.currencyexchangeapp.Service.imp.RateServiceImp;
import com.drill.currencyexchangeapp.dto.ExchangeRateApiResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RateServiceTest {

    @Mock
    private RateRepository rateRepository;

    @InjectMocks
    private RateServiceImp rateService;

    @Test
    public void given_Currency_when_retrieve_rates_then_return_rates() {
        Rate fromCurrency = Rate.builder()
                .currency("USD")
                .rate(1.00)
                .build();

        Rate toCurrency = Rate.builder()
                .currency("CNY")
                .rate(7.20)
                .build();

        when(rateRepository.findByName("USD")).thenReturn(fromCurrency);
        when(rateRepository.findByName("CNY")).thenReturn(toCurrency);

        double result = rateService.getExchangeRate("USD", "CNY");
        verify(rateRepository, times(1)).findByName("USD");
        assert (result == 7.20);

    }

}
