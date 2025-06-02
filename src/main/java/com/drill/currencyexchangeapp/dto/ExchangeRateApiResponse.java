package com.drill.currencyexchangeapp.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExchangeRateApiResponse {
    private String base_code;
    private Map<String, Double> conversion_rates;

}