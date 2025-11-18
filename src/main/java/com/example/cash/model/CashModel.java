package com.example.cash.model;

public class CashModel {
    private Double menorValor = null;
    private Double maiorValor = null;
    private String nomeMenorValor = "";
    private String nomeMaiorValor = "";

    public Double getMenorValor() {
        return menorValor;
    }

    private void setMenorValor(Double valorItem, String nomeDoItem) {
        if (this.menorValor == null) {
            this.menorValor = valorItem;
            this.nomeMenorValor = nomeDoItem;
        } else {
            if (valorItem > this.menorValor) {
                this.menorValor = valorItem;
                this.nomeMenorValor = nomeDoItem;
            }
        }
    }

    private void setMaiorValor(Double valorItem, String nomeDoItem) {
        if (this.maiorValor == null) {
            this.maiorValor = valorItem;
            this.nomeMaiorValor = nomeDoItem;
        } else {
            if (valorItem < this.maiorValor) {
                this.maiorValor = valorItem;
                this.nomeMaiorValor = nomeDoItem;
            }
        }

    }

    public Double getMaiorValor() {
        return maiorValor;
    }

    public String getNomeMenorValor() {
        return nomeMenorValor;
    }

    public String getNomeMaiorValor() {
        return nomeMaiorValor;
    }

    public void filtrarValores(Double valorItem, String nomeDoItem) {
        setMaiorValor(valorItem, nomeDoItem);
        setMenorValor(valorItem, nomeDoItem);
    }

    public Double findDiff() {
        Double diffValor = null;

        if (getMenorValor() != null) {

            diffValor = getMaiorValor() / getMenorValor();
        }

        return diffValor;
    }
}
