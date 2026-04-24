package org.example.marketplace_microengine.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
@Slf4j
public class CurrencyService {

    private final HttpClient httpClient =  HttpClient.newHttpClient();

    public void fetchExchangeRates(){
        HttpRequest request =  HttpRequest.newBuilder()
                .uri(URI.create("https://v6.exchangerate-api.com/v6/6a7ed766240bcd9018d60c59/latest/USD"))
                .GET()
                .build();

        log.info("Запрашиваю актуальный курс валют...");

        httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenAccept(json -> log.info("Курсы валют получены: " + json))
                        .exceptionally(ex ->{
                            log.error("Ошибка при получении курса: " + ex.getMessage());
                            return null;
                        });
    }
}
