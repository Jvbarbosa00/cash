# Cash API 💱

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.java.com/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green.svg)](https://spring.io/projects/spring-boot)
[![OpenFeign](https://img.shields.io/badge/Spring_Cloud-OpenFeign-blue.svg)](https://spring.io/projects/spring-cloud-openfeign)

Uma API REST desenvolvida em **Java** com **Spring Boot** para consulta, conversão e análise estatística de taxas de câmbio. 

O projeto integra-se a uma API externa de cotações para fornecer dados em tempo real e utiliza **Java Reflection** para processar dinamicamente dezenas de moedas globais.

## 🚀 Funcionalidades

- **Conversão Direta:** Calcula o valor de câmbio entre duas moedas específicas.
- **Análise de Extremos:** Identifica qual moeda possui a menor e a maior cotação baseada na moeda de referência.
- **Cálculo de Disparidade:** Calcula a diferença matemática entre a moeda mais valorizada e a menos valorizada do dia.
- **Relatórios:** Gera saídas em JSON ou HTML simples com resumos das cotações.
- **Troca de Base:** Permite alterar a moeda base da consulta (ex: de USD para BRL).

## 🛠️ Tecnologias Utilizadas

* **Java 17**
* **Spring Boot Web** (Criação da API REST)
* **Spring Cloud OpenFeign** (Cliente HTTP declarativo para consumir a API externa)
* **Lombok** (Redução de boilerplate code)
* **Java Reflection API** (Utilizada para iterar dinamicamente sobre os campos da classe `ConversionRates`)
* **Maven** (Gerenciamento de dependências)

## ⚙️ Configuração Necessária

Para que a aplicação funcione, é necessário configurar a URL da API provedora de dados. O projeto espera uma propriedade chamada `cash.api.url`.

1.  Abra (ou crie) o arquivo `src/main/resources/application.properties`.
2.  Adicione a linha abaixo com a URL da sua API de câmbio (exemplo usando *ExchangeRate-API*):

```properties
# Substitua a URL abaixo pela do seu provedor de dados
cash.api.url=[https://v6.exchangerate-api.com/v6/SUA_KEY_AQUI/latest](https://v6.exchangerate-api.com/v6/SUA_KEY_AQUI/latest)
```
## 📖 Documentação da API

A API roda por padrão na porta `8080` e todas as rotas possuem o prefixo `/CashApi`.

| Método | Endpoint | Descrição | Exemplo de Uso |
| :---: | :--- | :--- | :--- |
| `GET` | `/{moeda1}/{moeda2}/{valor}` | Converte um valor da moeda 1 para a moeda 2. | `/CashApi/USD/BRL/100` |
| `GET` | `/min` | Retorna a moeda com o menor valor nominal em relação à base. | `/CashApi/min` |
| `GET` | `/diff` | Retorna a diferença entre a maior e a menor moeda. | `/CashApi/diff` |
| `GET` | `/troca/{moeda}` | Altera a moeda base e lista todas as taxas (JSON). | `/CashApi/troca/EUR` |
| `GET` | `/list/{moeda}` | Retorna um relatório HTML com a diferença e lista de taxas. | `/CashApi/list/BRL` |

## 🌍 Moedas Suportadas

A API suporta conversão e consulta para mais de 150 moedas globais. Clique abaixo para ver a lista completa de códigos ISO 4217 suportados.

<details>
<summary><strong>🔽 Clique para expandir a lista de moedas</strong></summary>
<br>

| A-C | D-H | I-M | N-S | T-Z |
| :--- | :--- | :--- | :--- | :--- |
| **AED** (Dirham EAU) | **DJF** (Djibuti) | **IDR** (Indonésia) | **NAD** (Namíbia) | **THB** (Tailândia) |
| **AFN** (Afeganistão) | **DKK** (Dinamarca) | **ILS** (Israel) | **NGN** (Nigéria) | **TJS** (Tajiquistão) |
| **ALL** (Albânia) | **DOP** (Rep. Dominicana) | **IMP** (Ilha de Man) | **NIO** (Nicarágua) | **TMT** (Turcomenistão) |
| **AMD** (Armênia) | **DZD** (Argélia) | **INR** (Índia) | **NOK** (Noruega) | **TND** (Tunísia) |
| **ANG** (Antilhas) | **EGP** (Egito) | **IQD** (Iraque) | **NPR** (Nepal) | **TOP** (Tonga) |
| **AOA** (Angola) | **ERN** (Eritreia) | **IRR** (Irã) | **NZD** (Nova Zelândia) | **TRY** (Turquia) |
| **ARS** (Argentina) | **ETB** (Etiópia) | **ISK** (Islândia) | **OMR** (Omã) | **TTD** (Trinidad) |
| **AUD** (Austrália) | **EUR** (Euro) | **JEP** (Jersey) | **PAB** (Panamá) | **TVD** (Tuvalu) |
| **AWG** (Aruba) | **FJD** (Fiji) | **JMD** (Jamaica) | **PEN** (Peru) | **TWD** (Taiwan) |
| **AZN** (Azerbaijão) | **FKP** (Ilhas Malvinas) | **JOD** (Jordânia) | **PGK** (Papua N. Guiné) | **TZS** (Tanzânia) |
| **BAM** (Bósnia) | **FOK** (Ilhas Faroé) | **JPY** (Japão) | **PHP** (Filipinas) | **UAH** (Ucrânia) |
| **BBD** (Barbados) | **GBP** (Libra Esterlina) | **KES** (Quênia) | **PKR** (Paquistão) | **UGX** (Uganda) |
| **BDT** (Bangladesh) | **GEL** (Geórgia) | **KGS** (Quirguistão) | **PLN** (Polônia) | **USD** (Dólar EUA) |
| **BGN** (Bulgária) | **GGP** (Guernsey) | **KHR** (Camboja) | **PYG** (Paraguai) | **UYU** (Uruguai) |
| **BHD** (Bahrein) | **GHS** (Gana) | **KID** (Kiribati) | **QAR** (Catar) | **UZS** (Uzbequistão) |
| **BIF** (Burundi) | **GIP** (Gibraltar) | **KMF** (Comores) | **RON** (Romênia) | **VES** (Venezuela) |
| **BMD** (Bermudas) | **GMD** (Gâmbia) | **KRW** (Coreia do Sul) | **RSD** (Sérvia) | **VND** (Vietnã) |
| **BND** (Brunei) | **GNF** (Guiné) | **KWD** (Kuwait) | **RUB** (Rússia) | **VUV** (Vanuatu) |
| **BOB** (Bolívia) | **GTQ** (Guatemala) | **KYD** (Ilhas Cayman) | **RWF** (Ruanda) | **WST** (Samoa) |
| **BRL** (Brasil) | **GYD** (Guiana) | **KZT** (Cazaquistão) | **SAR** (Arábia Saudita) | **XAF** (Áfr. Central) |
| **BSD** (Bahamas) | **HKD** (Hong Kong) | **LAK** (Laos) | **SBD** (Ilhas Salomão) | **XCD** (Caribe Or.) |
| **BTN** (Butão) | **HNL** (Honduras) | **LBP** (Líbano) | **SCR** (Seychelles) | **XCG** (Caribe) |
| **BWP** (Botsuana) | **HRK** (Croácia) | **LKR** (Sri Lanka) | **SDG** (Sudão) | **XDR** (FMI) |
| **BYN** (Bielorrússia) | **HTG** (Haiti) | **LRD** (Libéria) | **SEK** (Suécia) | **XOF** (Áfr. Ocid.) |
| **BZD** (Belize) | **HUF** (Hungria) | **LSL** (Lesoto) | **SGD** (Cingapura) | **XPF** (Franco CFP) |
| **CAD** (Canadá) |  | **LYD** (Líbia) | **SHP** (Santa Helena) | **YER** (Iêmen) |
| **CDF** (Congo) |  | **MAD** (Marrocos) | **SLE** (Serra Leoa) | **ZAR** (Áfr. do Sul) |
| **CHF** (Suíça) |  | **MDL** (Moldávia) | **SLL** (Serra Leoa) | **ZMW** (Zâmbia) |
| **CLP** (Chile) |  | **MGA** (Madagascar) | **SOS** (Somália) | **ZWL** (Zimbábue) |
| **CNY** (China) |  | **MKD** (Macedônia) | **SRD** (Suriname) |  |
| **COP** (Colômbia) |  | **MMK** (Mianmar) | **SSP** (Sudão do Sul) |  |
| **CRC** (Costa Rica) |  | **MNT** (Mongólia) | **STN** (São Tomé) |  |
| **CUP** (Cuba) |  | **MOP** (Macau) | **SYP** (Síria) |  |
| **CVE** (Cabo Verde) |  | **MRU** (Mauritânia) | **SZL** (Eswatini) |  |
| **CZK** (Rep. Checa) |  | **MUR** (Maurício) |  |  |
|  |  | **MVR** (Maldivas) |  |  |
|  |  | **MWK** (Malawi) |  |  |
|  |  | **MXN** (México) |  |  |
|  |  | **MYR** (Malásia) |  |  |
|  |  | **MZN** (Moçambique) |  |  |

</details>
