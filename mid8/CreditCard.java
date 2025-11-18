package com.example.mid8;

import javafx.scene.control.Alert;

import java.time.LocalDate;

public class CreditCard {

    private String cardNo ;
    private String holderName ;
    private LocalDate  expiryDate;
    private String gatewayName ;
    private int  creditLimit ;
    private String cardType ;



    public void showCardInfoToAlert() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Card Information ");
        alert.setContentText(this.toString());
        alert.showAndWait();
    }

    public CreditCard(String cardNo, String holderName, LocalDate expiryDate, String gatewayName, int creditLimit, String cardType) {
        this.cardNo = cardNo;
        this.holderName = holderName;
        this.expiryDate = expiryDate;
        this.gatewayName = gatewayName;
        this.creditLimit = creditLimit;
        this.cardType = cardType;
    }

    public String getCardNo() {
        return cardNo;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getGatewayName() {
        return gatewayName;
    }

    public void setGatewayName(String gatewayName) {
        this.gatewayName = gatewayName;
    }

    public int getCreditLimit() {
        return creditLimit;
    }

    public void setCreditLimit(int creditLimit) {
        this.creditLimit = creditLimit;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    @Override
    public String toString() {
        return "CreditCard{" +
                "cardNo='" + cardNo + '\'' +
                ", holderName='" + holderName + '\'' +
                ", expiryDate=" + expiryDate +
                ", gatewayName='" + gatewayName + '\'' +
                ", creditLimit=" + creditLimit +
                ", cardType='" + cardType + '\'' +
                '}';
    }
}
