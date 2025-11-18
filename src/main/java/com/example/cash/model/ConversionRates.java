package com.example.cash.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

@Data
@EqualsAndHashCode(of = "id")

@Entity
@Table(name = "tb_conversion")
public class ConversionRates implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @JsonProperty("USD")
    private double uSD;
    @JsonProperty("AED")
    private double aED;
    @JsonProperty("AFN")
    private double aFN;
    @JsonProperty("ALL")
    @Column(name = "ALLL")
    private double aLL;
    @JsonProperty("AMD")
    private double aMD;
    @JsonProperty("ANG")
    private double aNG;
    @JsonProperty("AOA")
    private double aOA;
    @JsonProperty("ARS")
    private double aRS;
    @JsonProperty("AUD")
    private double aUD;
    @JsonProperty("AWG")
    private double aWG;
    @JsonProperty("AZN")
    private double aZN;
    @JsonProperty("BAM")
    private double bAM;
    @JsonProperty("BBD")
    private double bBD;
    @JsonProperty("BDT")
    private double bDT;
    @JsonProperty("BGN")
    private double bGN;
    @JsonProperty("BHD")
    private double bHD;
    @JsonProperty("BIF")
    private double bIF;
    @JsonProperty("BMD")
    private double bMD;
    @JsonProperty("BND")
    private double bND;
    @JsonProperty("BOB")
    private double bOB;
    @JsonProperty("BRL")
    private double bRL;
    @JsonProperty("BSD")
    private double bSD;
    @JsonProperty("BTN")
    private double bTN;
    @JsonProperty("BWP")
    private double bWP;
    @JsonProperty("BYN")
    private double bYN;
    @JsonProperty("BZD")
    private double bZD;
    @JsonProperty("CAD")
    private double cAD;
    @JsonProperty("CDF")
    private double cDF;
    @JsonProperty("CHF")
    private double cHF;
    @JsonProperty("CLP")
    private double cLP;
    @JsonProperty("CNY")
    private double cNY;
    @JsonProperty("COP")
    private double cOP;
    @JsonProperty("CRC")
    private double cRC;
    @JsonProperty("CUP")
    private double cUP;
    @JsonProperty("CVE")
    private double cVE;
    @JsonProperty("CZK")
    private double cZK;
    @JsonProperty("DJF")
    private double dJF;
    @JsonProperty("DKK")
    private double dKK;
    @JsonProperty("DOP")
    private double dOP;
    @JsonProperty("DZD")
    private double dZD;
    @JsonProperty("EGP")
    private double eGP;
    @JsonProperty("ERN")
    private double eRN;
    @JsonProperty("ETB")
    private double eTB;
    @JsonProperty("EUR")
    private double eUR;
    @JsonProperty("FJD")
    private double fJD;
    @JsonProperty("FKP")
    private double fKP;
    @JsonProperty("FOK")
    private double fOK;
    @JsonProperty("GBP")
    private double gBP;
    @JsonProperty("GEL")
    private double gEL;
    @JsonProperty("GGP")
    private double gGP;
    @JsonProperty("GHS")
    private double gHS;
    @JsonProperty("GIP")
    private double gIP;
    @JsonProperty("GMD")
    private double gMD;
    @JsonProperty("GNF")
    private double gNF;
    @JsonProperty("GTQ")
    private double gTQ;
    @JsonProperty("GYD")
    private double gYD;
    @JsonProperty("HKD")
    private double hKD;
    @JsonProperty("HNL")
    private double hNL;
    @JsonProperty("HRK")
    private double hRK;
    @JsonProperty("HTG")
    private double hTG;
    @JsonProperty("HUF")
    private double hUF;
    @JsonProperty("IDR")
    private double iDR;
    @JsonProperty("ILS")
    private double iLS;
    @JsonProperty("IMP")
    private double iMP;
    @JsonProperty("INR")
    private double iNR;
    @JsonProperty("IQD")
    private double iQD;
    @JsonProperty("IRR")
    private double iRR;
    @JsonProperty("ISK")
    private double iSK;
    @JsonProperty("JEP")
    private double jEP;
    @JsonProperty("JMD")
    private double jMD;
    @JsonProperty("JOD")
    private double jOD;
    @JsonProperty("JPY")
    private double jPY;
    @JsonProperty("KES")
    private double kES;
    @JsonProperty("KGS")
    private double kGS;
    @JsonProperty("KHR")
    private double kHR;
    @JsonProperty("KID")
    private double kID;
    @JsonProperty("KMF")
    private double kMF;
    @JsonProperty("KRW")
    private double kRW;
    @JsonProperty("KWD")
    private double kWD;
    @JsonProperty("KYD")
    private double kYD;
    @JsonProperty("KZT")
    private double kZT;
    @JsonProperty("LAK")
    private double lAK;
    @JsonProperty("LBP")
    private double lBP;
    @JsonProperty("LKR")
    private double lKR;
    @JsonProperty("LRD")
    private double lRD;
    @JsonProperty("LSL")
    private double lSL;
    @JsonProperty("LYD")
    private double lYD;
    @JsonProperty("MAD")
    private double mAD;
    @JsonProperty("MDL")
    private double mDL;
    @JsonProperty("MGA")
    private double mGA;
    @JsonProperty("MKD")
    private double mKD;
    @JsonProperty("MMK")
    private double mMK;
    @JsonProperty("MNT")
    private double mNT;
    @JsonProperty("MOP")
    private double mOP;
    @JsonProperty("MRU")
    private double mRU;
    @JsonProperty("MUR")
    private double mUR;
    @JsonProperty("MVR")
    private double mVR;
    @JsonProperty("MWK")
    private double mWK;
    @JsonProperty("MXN")
    private double mXN;
    @JsonProperty("MYR")
    private double mYR;
    @JsonProperty("MZN")
    private double mZN;
    @JsonProperty("NAD")
    private double nAD;
    @JsonProperty("NGN")
    private double nGN;
    @JsonProperty("NIO")
    private double nIO;
    @JsonProperty("NOK")
    private double nOK;
    @JsonProperty("NPR")
    private double nPR;
    @JsonProperty("NZD")
    private double nZD;
    @JsonProperty("OMR")
    private double oMR;
    @JsonProperty("PAB")
    private double pAB;
    @JsonProperty("PEN")
    private double pEN;
    @JsonProperty("PGK")
    private double pGK;
    @JsonProperty("PHP")
    private double pHP;
    @JsonProperty("PKR")
    private double pKR;
    @JsonProperty("PLN")
    private double pLN;
    @JsonProperty("PYG")
    private double pYG;
    @JsonProperty("QAR")
    private double qAR;
    @JsonProperty("RON")
    private double rON;
    @JsonProperty("RSD")
    private double rSD;
    @JsonProperty("RUB")
    private double rUB;
    @JsonProperty("RWF")
    private double rWF;
    @JsonProperty("SAR")
    private double sAR;
    @JsonProperty("SBD")
    private double sBD;
    @JsonProperty("SCR")
    private double sCR;
    @JsonProperty("SDG")
    private double sDG;
    @JsonProperty("SEK")
    private double sEK;
    @JsonProperty("SGD")
    private double sGD;
    @JsonProperty("SHP")
    private double sHP;
    @JsonProperty("SLE")
    private double sLE;
    @JsonProperty("SLL")
    private double sLL;
    @JsonProperty("SOS")
    private double sOS;
    @JsonProperty("SRD")
    private double sRD;
    @JsonProperty("SSP")
    private double sSP;
    @JsonProperty("STN")
    private double sTN;
    @JsonProperty("SYP")
    private double sYP;
    @JsonProperty("SZL")
    private double sZL;
    @JsonProperty("THB")
    private double tHB;
    @JsonProperty("TJS")
    private double tJS;
    @JsonProperty("TMT")
    private double tMT;
    @JsonProperty("TND")
    private double tND;
    @JsonProperty("TOP")
    private double tOP;
    @JsonProperty("TRY")
    private double tRY;
    @JsonProperty("TTD")
    private double tTD;
    @JsonProperty("TVD")
    private double tVD;
    @JsonProperty("TWD")
    private double tWD;
    @JsonProperty("TZS")
    private double tZS;
    @JsonProperty("UAH")
    private double uAH;
    @JsonProperty("UGX")
    private double uGX;
    @JsonProperty("UYU")
    private double uYU;
    @JsonProperty("UZS")
    private double uZS;
    @JsonProperty("VES")
    private double vES;
    @JsonProperty("VND")
    private double vND;
    @JsonProperty("VUV")
    private double vUV;
    @JsonProperty("WST")
    private double wST;
    @JsonProperty("XAF")
    private double xAF;
    @JsonProperty("XCD")
    private double xCD;
    @JsonProperty("XCG")
    private double xCG;
    @JsonProperty("XDR")
    private double xDR;
    @JsonProperty("XOF")
    private double xOF;
    @JsonProperty("XPF")
    private double xPF;
    @JsonProperty("YER")
    private double yER;
    @JsonProperty("ZAR")
    private double zAR;
    @JsonProperty("ZMW")
    private double zMW;
    @JsonProperty("ZWL")
    private double zWL;

    public double getbRL() {
        return bRL;
    }

    @Override
    public String toString() {
        return "ConversionRates{" +
                "uSD=" + uSD +
                ", aED=" + aED +
                ", aFN=" + aFN +
                ", aLL=" + aLL +
                ", aMD=" + aMD +
                ", aNG=" + aNG +
                ", aOA=" + aOA +
                ", aRS=" + aRS +
                ", aUD=" + aUD +
                ", aWG=" + aWG +
                ", aZN=" + aZN +
                ", bAM=" + bAM +
                ", bBD=" + bBD +
                ", bDT=" + bDT +
                ", bGN=" + bGN +
                ", bHD=" + bHD +
                ", bIF=" + bIF +
                ", bMD=" + bMD +
                ", bND=" + bND +
                ", bOB=" + bOB +
                ", bRL=" + bRL +
                ", bSD=" + bSD +
                ", bTN=" + bTN +
                ", bWP=" + bWP +
                ", bYN=" + bYN +
                ", bZD=" + bZD +
                ", cAD=" + cAD +
                ", cDF=" + cDF +
                ", cHF=" + cHF +
                ", cLP=" + cLP +
                ", cNY=" + cNY +
                ", cOP=" + cOP +
                ", cRC=" + cRC +
                ", cUP=" + cUP +
                ", cVE=" + cVE +
                ", cZK=" + cZK +
                ", dJF=" + dJF +
                ", dKK=" + dKK +
                ", dOP=" + dOP +
                ", dZD=" + dZD +
                ", eGP=" + eGP +
                ", eRN=" + eRN +
                ", eTB=" + eTB +
                ", eUR=" + eUR +
                ", fJD=" + fJD +
                ", fKP=" + fKP +
                ", fOK=" + fOK +
                ", gBP=" + gBP +
                ", gEL=" + gEL +
                ", gGP=" + gGP +
                ", gHS=" + gHS +
                ", gIP=" + gIP +
                ", gMD=" + gMD +
                ", gNF=" + gNF +
                ", gTQ=" + gTQ +
                ", gYD=" + gYD +
                ", hKD=" + hKD +
                ", hNL=" + hNL +
                ", hRK=" + hRK +
                ", hTG=" + hTG +
                ", hUF=" + hUF +
                ", iDR=" + iDR +
                ", iLS=" + iLS +
                ", iMP=" + iMP +
                ", iNR=" + iNR +
                ", iQD=" + iQD +
                ", iRR=" + iRR +
                ", iSK=" + iSK +
                ", jEP=" + jEP +
                ", jMD=" + jMD +
                ", jOD=" + jOD +
                ", jPY=" + jPY +
                ", kES=" + kES +
                ", kGS=" + kGS +
                ", kHR=" + kHR +
                ", kID=" + kID +
                ", kMF=" + kMF +
                ", kRW=" + kRW +
                ", kWD=" + kWD +
                ", kYD=" + kYD +
                ", kZT=" + kZT +
                ", lAK=" + lAK +
                ", lBP=" + lBP +
                ", lKR=" + lKR +
                ", lRD=" + lRD +
                ", lSL=" + lSL +
                ", lYD=" + lYD +
                ", mAD=" + mAD +
                ", mDL=" + mDL +
                ", mGA=" + mGA +
                ", mKD=" + mKD +
                ", mMK=" + mMK +
                ", mNT=" + mNT +
                ", mOP=" + mOP +
                ", mRU=" + mRU +
                ", mUR=" + mUR +
                ", mVR=" + mVR +
                ", mWK=" + mWK +
                ", mXN=" + mXN +
                ", mYR=" + mYR +
                ", mZN=" + mZN +
                ", nAD=" + nAD +
                ", nGN=" + nGN +
                ", nIO=" + nIO +
                ", nOK=" + nOK +
                ", nPR=" + nPR +
                ", nZD=" + nZD +
                ", oMR=" + oMR +
                ", pAB=" + pAB +
                ", pEN=" + pEN +
                ", pGK=" + pGK +
                ", pHP=" + pHP +
                ", pKR=" + pKR +
                ", pLN=" + pLN +
                ", pYG=" + pYG +
                ", qAR=" + qAR +
                ", rON=" + rON +
                ", rSD=" + rSD +
                ", rUB=" + rUB +
                ", rWF=" + rWF +
                ", sAR=" + sAR +
                ", sBD=" + sBD +
                ", sCR=" + sCR +
                ", sDG=" + sDG +
                ", sEK=" + sEK +
                ", sGD=" + sGD +
                ", sHP=" + sHP +
                ", sLE=" + sLE +
                ", sLL=" + sLL +
                ", sOS=" + sOS +
                ", sRD=" + sRD +
                ", sSP=" + sSP +
                ", sTN=" + sTN +
                ", sYP=" + sYP +
                ", sZL=" + sZL +
                ", tHB=" + tHB +
                ", tJS=" + tJS +
                ", tMT=" + tMT +
                ", tND=" + tND +
                ", tOP=" + tOP +
                ", tRY=" + tRY +
                ", tTD=" + tTD +
                ", tVD=" + tVD +
                ", tWD=" + tWD +
                ", tZS=" + tZS +
                ", uAH=" + uAH +
                ", uGX=" + uGX +
                ", uYU=" + uYU +
                ", uZS=" + uZS +
                ", vES=" + vES +
                ", vND=" + vND +
                ", vUV=" + vUV +
                ", wST=" + wST +
                ", xAF=" + xAF +
                ", xCD=" + xCD +
                ", xCG=" + xCG +
                ", xDR=" + xDR +
                ", xOF=" + xOF +
                ", xPF=" + xPF +
                ", yER=" + yER +
                ", zAR=" + zAR +
                ", zMW=" + zMW +
                ", zWL=" + zWL +
                '}';
    }
}
