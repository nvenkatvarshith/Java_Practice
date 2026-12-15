package MiniBankingSystem.Bank;

import MiniBankingSystem.Account.Account;

import java.util.HashMap;
import java.util.Map;

public class Bank {
    private String name;
    private String address;
    private String ifsc;
    private Map<Long, Account> accounts;

    public Bank(String name, String address, String ifsc) {
        this.name = name;
        this.address = address;
        this.ifsc = ifsc;
        this.accounts = new HashMap<>();
    }

    public void displaySelfDetails(){
        System.out.println("=====BANK DETAILS=====");
        System.out.println(name+" | "+address+" | "+ifsc);
        for(Long accNo: accounts.keySet()){
            System.out.println(accounts.get(accNo));
        }
    }

    @Override
    public String toString(){
        return name+" | "+address+" | "+ifsc;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getIfsc() {
        return ifsc;
    }

    public void setIfsc(String ifsc) {
        this.ifsc = ifsc;
    }

    public Map<Long,Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(Map<Long,Account> accounts) {
        this.accounts = accounts;
    }
}
