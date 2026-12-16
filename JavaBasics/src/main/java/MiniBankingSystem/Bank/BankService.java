package MiniBankingSystem.Bank;

import MiniBankingSystem.Account.Account;
import MiniBankingSystem.Exception.AccountNotFoundException;

import java.util.Map;
import java.util.Scanner;

public class BankService {
    static Scanner sc = new Scanner(System.in);
    public static void addAccountToBank(Bank bank, Account account){
        Map<Long,Account> accountList = bank.getAccounts();
        account.setAccountNo(accountList.size()+1);
        accountList.put(account.getAccountNo(),account);
        bank.setAccounts(accountList);
    }

    public static Account getBankAccount(Bank bank){
        System.out.println("Enter Account Number");
        long accNo = sc.nextLong();
        Account account = bank.getAccounts().get(accNo);
        if (account == null) {
            throw new AccountNotFoundException("Account " + accNo + " not found in " + bank.getName());
        }
        return account;
    }
}
