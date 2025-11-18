package com.example.cash.controller;

import com.example.cash.exception.CashException;
import com.example.cash.service.CashService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/CashApi")
public class CashController {
    private final CashService service;

    public CashController(CashService service) {
        this.service = service;
    }

    @GetMapping("/{moeda1}/{moeda2}/{valor}")
    public String executeConversion(
            @PathVariable("moeda1") String moeda1,
            @PathVariable("moeda2") String moeda2,
            @PathVariable("valor") double valor) throws IllegalAccessException {
        return service.executeConversion(moeda1, moeda2, valor);
    }

    @GetMapping("/min")
    public String buscaMenorValor() throws IllegalAccessException {
        return service.buscaMenorValor();
    }

    @GetMapping("/diff")
    public String buscarDiferenca() throws IllegalAccessException {
        return service.buscarDiferenca();
    }

    @GetMapping("/troca/{moedaVar}")
    public String trocaDeMoeda(@PathVariable("moedaVar") String moedaVar) {
        return service.trocarDeMoeda(moedaVar);
    }

    @GetMapping("/list/{moedaVar}")
    public String conversaoMoeda(@PathVariable("moedaVar") String moedaVar) throws IllegalAccessException {
        return service.conversaoMoeda(moedaVar);
    }
}
