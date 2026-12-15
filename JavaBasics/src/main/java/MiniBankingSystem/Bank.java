package MiniBankingSystem;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String name;
    private String address;
    private String ifsc;
    private List<Account> accounts;

    public Bank(String name, String address, String ifsc) {
        this.name = name;
        this.address = address;
        this.ifsc = ifsc;
        this.accounts = new ArrayList<>();
    }

    public void displaySelfDetails(){
        System.out.println("=====BANK DETAILS=====");
        System.out.println(name+" | "+address+" | "+ifsc);
        for(Account a: accounts){
            System.out.println(a);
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

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }
}
