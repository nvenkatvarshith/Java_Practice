package MiniBankingSystem.Account;


import MiniBankingSystem.Bank.Bank;

import java.util.Objects;

public class Account {
    private long accountNo;
    private double bankBalance;
    private AccountType accountType;
    private Card card;
    private Bank bank;


    public Account(AccountType accountType, Bank bank) {
        this.accountNo = 0;
        this.bankBalance = 0.0;
        this.accountType = accountType;
        this.card = null;
        this.bank = bank;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) {
            return true;
        }
        if(obj == null){
            return false;
        }
        Account acc = (Account) obj;
        if(this.accountNo == acc.accountNo){
            return Objects.equals(this.bank.getIfsc(), acc.bank.getIfsc());
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountNo, bank.getIfsc());
    }

    public String toString(){
        return "Account Number:  " + accountNo + " || AccountType: "+ accountType + " || Bank Balance: "+ bankBalance + " || Bank: "+ bank.getName();
    }

    public long getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(long accountNo) {
        this.accountNo = accountNo;
    }

    public double getBankBalance() {
        return bankBalance;
    }

    public void setBankBalance(double bankBalance) {
        if(bankBalance < 0){
            System.out.println("Enter proper value for bank account");
            return;
        }
        this.bankBalance = bankBalance;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public Bank getBank() {
        return bank;
    }

    public void setBank(Bank bank) {
        this.bank = bank;
    }
}
