package com.example.cash.service;

import com.example.cash.client.CashClient;
import com.example.cash.exception.CashException;
import com.example.cash.model.CashModel;
import com.example.cash.model.ConversionRates;
import com.example.cash.model.dto.Root;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

@Service
public class CashService {

    private final CashClient client;

    public CashService(CashClient client) {
        this.client = client;
    }


    public String executeConversion(String moeda1, String moeda2, double valor) throws IllegalAccessException {
        Double valorMoeda1 = null;
        Double valorMoeda2 = null;


        Root rootConversions = client.getRootConversions("USD");
        ConversionRates conversionRates = rootConversions.getConversion_rates();

        Class<?> classe = conversionRates.getClass();

        Field[] campos = classe.getDeclaredFields();

        for (Field campo : campos) {
            if (campo.getName().equalsIgnoreCase(moeda1)) {
                campo.setAccessible(true);
                valorMoeda1 = (Double) campo.get(conversionRates);
            } else if (campo.getName().equalsIgnoreCase(moeda2)) {
                campo.setAccessible(true);
                valorMoeda2 = (Double) campo.get(conversionRates);
            }
        }
        if (valorMoeda1 == null) {
            throw new CashException("A moeda de origem '" + moeda1 + "' não é suportada ou inválida.");
        }

        if (valorMoeda2 == null) {
            throw new CashException("A moeda de destino '" + moeda2 + "' não é suportada ou inválida.");
        }

        System.out.println(moeda1 + ": " + valorMoeda1);
        System.out.println(moeda2 + ": " + valorMoeda2);
        double valorEmUsd = valor / valorMoeda1;
        double valorConvertido = valorEmUsd * valorMoeda2;

        return String.valueOf(valorConvertido);

    }

    public String buscaMenorValor() throws IllegalAccessException {

        CashModel cashModel = fillCashModel();

        return "a moada com o menor valor é: " + cashModel.getNomeMenorValor() + ": " + cashModel.getMenorValor();
    }

    public String buscarDiferenca() throws IllegalAccessException {

        CashModel cashModel = fillCashModel();
        Double diff = cashModel.findDiff();

        NumberFormat formatter = new DecimalFormat("#0.########", new java.text.DecimalFormatSymbols(Locale.US));
        String diffFormatado = formatter.format(diff);

        return "<html>a moeda menor é: " + cashModel.getNomeMenorValor() + ": " + cashModel.getMenorValor()
                + " e a moeda maior é: " + cashModel.getNomeMaiorValor() + ": " + cashModel.getMaiorValor() +
                " a diferença das moedas é: " + diffFormatado + "</html>";

    }

    private CashModel fillCashModel() throws IllegalAccessException {
        CashModel cashModel = new CashModel();

        Root rootConversions = client.getRootConversions("USD");
        ConversionRates conversionRates = rootConversions.getConversion_rates();

        Class<?> classeValor = conversionRates.getClass();

        Field[] campos = classeValor.getDeclaredFields();

        for (Field campo : campos) {
            campo.setAccessible(true);
            Double valorItem = (Double) campo.get(conversionRates);
            cashModel.filtrarValores(valorItem, campo.getName());
        }
        return cashModel;
    }

    public String trocarDeMoeda(String moedaVar) {

        Root rootConversions = client.getRootConversions(moedaVar);
        ConversionRates conversionRates = rootConversions.getConversion_rates();

        return conversionRates.toString();
    }

    public String conversaoMoeda(String moedaVar) throws IllegalAccessException {
        trocarDeMoeda(moedaVar);
        buscarDiferenca();

        Root rootConversions = client.getRootConversions(moedaVar);
        ConversionRates conversionRates = rootConversions.getConversion_rates();

        CashModel cashModel = fillCashModel();
        Double diff = cashModel.findDiff();

        NumberFormat formatter = new DecimalFormat("#0.########", new java.text.DecimalFormatSymbols(Locale.US));
        String diffFormatado = formatter.format(diff);

        return "<html>a moeda menor é: " + cashModel.getNomeMenorValor() + ": " + cashModel.getMenorValor()
                + " e a moeda maior é: " + cashModel.getNomeMaiorValor() + ": " + cashModel.getMaiorValor() +
                " diferença das moedas é: " + diffFormatado + "<br>" + conversionRates.toString() + "</html>";

    }
}



