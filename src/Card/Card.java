package Card;

import Account.Account;

import java.time.LocalDate;

public class Card {
    private String cardNumber;
    private String cardHolderName;
    private final String hashedPin;
    private LocalDate expirationDate;

    public Card(String cardNumber, String cardHolderName, String hashedPin) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.hashedPin = hashedPin;

    }


    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }

    public void setCardHolderName(String cardHolderName) {
        this.cardHolderName = cardHolderName;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }
}
