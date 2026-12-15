package MiniBankingSystem;

import java.util.List;
import java.util.Scanner;

public class BankService {
    static Scanner sc = new Scanner(System.in);
    public static void addAccountToBank(Bank bank, Account account){
        List<Account> accountList = bank.getAccounts();
        account.setAccountNo(accountList.size()+1);
        accountList.add(account);
        bank.setAccounts(accountList);
    }

    public static Account getBankAccount(Bank bank){
        System.out.println("Enter Account Number");
        long accNo = sc.nextLong();
        Account fetchedAccount = null;
        for(Account acc: bank.getAccounts()){
            if(acc.getAccountNo() == accNo){
                fetchedAccount = acc;
            }
        }
        return fetchedAccount;
    }
}
