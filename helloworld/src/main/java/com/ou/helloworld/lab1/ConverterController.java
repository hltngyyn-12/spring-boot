package com.ou.helloworld.lab1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConverterController {

    public record CurrencyResult(double usd, double vnd) {
    }

    @GetMapping("/convert")
    public CurrencyResult convert(@RequestParam(defaultValue = "1") double usd) {
        double rate = 25000;
        double vnd = usd * rate;
        return new CurrencyResult(usd, vnd);
    }
}