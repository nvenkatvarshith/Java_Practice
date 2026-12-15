package MiniBankingSystem;

import java.time.LocalDate;
import java.util.Date;
import java.util.concurrent.ThreadLocalRandom;

public class Card {
    private String cardNo;
    private int cvv;
    private int pin;
    private LocalDate expirydate;

    Card(int pin){
        this.cardNo = "4111"+ ThreadLocalRandom.current().nextInt(10_000_000, 100_000_000);
        this.cvv = ThreadLocalRandom.current().nextInt(100,1000);
        this.pin = pin;
        this.expirydate = LocalDate.now().plusYears(2);
    }

    public String toString(){
        return "Card No: "+cardNo+"\ncvv: "+cvv+"\nExpiry Date: "+expirydate;
    }

    public String getCardNo(){
        return cardNo;
    }

    public void setCardNo(String cardNo){
        this.cardNo = cardNo;
    }

    public int getCvv() {
        return cvv;
    }

    public void setCvv(int cvv) {
        this.cvv = cvv;
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    public LocalDate getExpirydate() {
        return expirydate;
    }

    public void setExpirydate(LocalDate expirydate) {
        this.expirydate = expirydate;
    }
}
