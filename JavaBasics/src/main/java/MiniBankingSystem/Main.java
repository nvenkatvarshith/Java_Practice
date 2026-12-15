package MiniBankingSystem;

import MiniBankingSystem.Account.Account;
import MiniBankingSystem.Account.AccountType;
import MiniBankingSystem.Account.Card;
import MiniBankingSystem.Bank.Bank;
import MiniBankingSystem.Bank.BankService;
import MiniBankingSystem.Exception.AccountNotFoundException;
import MiniBankingSystem.Exception.InsufficientFundsException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static List<Bank> bankList = new ArrayList<>();
    public static void main(String[] args){
        bankList.add(new Bank("Axis Bank","Habsiguda","UTIB00002"));
        bankList.add(new Bank("SBI Bank","Tilak Nagar","SBI000032"));
        bankList.add(new Bank("HDFC Bank","Golnaka","HDFC000212"));
        int choice;
        do{
            System.out.println("=====Welcome to BMS======");
            System.out.println(" 1. Create new bank account \n 2. Show all accounts in bank \n 3. ATM \n 4. Exit");
            choice = sc.nextInt();
            switch(choice){
                case 1: createAccount();
                    break;
                case 2: showBankAccounts();
                    break;
                case 3:
                    try{
                        atmServices();
                    }catch (RuntimeException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                default:
                    System.out.println("Thank you for banking with us");
            }
        }while(choice<4);

    }

    static void createAccount(){
        System.out.println("Enter the bank where you want to create account");;
        showBankList();
        int selectedBank = sc.nextInt()-1;
        if(selectedBank > bankList.size()){
            System.out.println("Choose bank from the list");
            return;
        }
        System.out.println("======Enter account details======");
        System.out.println("Choose Account Type. \n1.SAVINGS \n2.CURRENT");
        int selectedAccountType = sc.nextInt()-1;
        Account newAccount = new Account(AccountType.values()[selectedAccountType], bankList.get(selectedBank));
        BankService.addAccountToBank(bankList.get(selectedBank), newAccount);
        System.out.println("=====Account Created=====");
        System.out.println(newAccount);
    }

    static void atmServices(){
        System.out.println("======Welcome to ATM=====");
        System.out.println("Choose your bank");
        showBankList();
        int selectedBank = sc.nextInt()-1;
        if(selectedBank > bankList.size()){
            System.out.println("Choose bank from the list");
            return;
        }
        Bank bank = bankList.get(selectedBank);
        Account fetchedAccount = BankService.getBankAccount(bank);
        if(fetchedAccount == null){
            throw new AccountNotFoundException("===Account Not Found!!!===");
        }
        System.out.println("1. Request New Card \n2. Set New Pin \n3. Withdrawal \n4. Deposit");
        int selectedChoice = sc.nextInt();
        switch (selectedChoice){
            case 1: requestNewCard(bank,fetchedAccount);
                break;
            case 2: setNewPin(bank,fetchedAccount);
                break;
            case 3: withdrawAmount(bank,fetchedAccount);
                break;
            case 4: depositAmount(bank, fetchedAccount);
                break;
            default:
                System.out.println("====Exiting ATM Serivces====");
        }

    }

    static void requestNewCard(Bank bank, Account fetchedAccount){
        System.out.println("Enter Pin for the card");
        int enteredPin = sc.nextInt();
        Card newCard = new Card(enteredPin);
        fetchedAccount.setCard(newCard);
        System.out.println("Card creation completed successfully");
        System.out.println(newCard);
    }

    static void setNewPin(Bank bank, Account fetchedAccount){
        System.out.println("Enter card no");
        String enteredCardNo = sc.next();
        if(!fetchedAccount.getCard().getCardNo().equals(enteredCardNo)){
            System.out.println("===Wrong card number===");
            return;
        }
        System.out.println("Enter Pin for the card");
        int enteredPin = sc.nextInt();
        fetchedAccount.getCard().setPin(enteredPin);
        System.out.println("Pin reset successful!!!");
    }

    static void withdrawAmount(Bank bank, Account fetchedAccount){
        System.out.println("Enter Card No");
        String enteredCardNo = sc.next();
        Card fetchedCard = fetchedAccount.getCard();
        if (fetchedCard == null) {
            System.out.println("=== No card linked to this account. Request a card first. ===");
            return;
        }
        if(!fetchedCard.getCardNo().equals(enteredCardNo)){
            System.out.println("===Wrong card number===");
            return;
        }
        System.out.println("Enter Pin for the card");
        int enteredPin = sc.nextInt();
        if(!(enteredPin == fetchedCard.getPin())){
            System.out.println("Wrong pin");
            return;
        }
        System.out.println("Enter Amount to withdraw");
        double enteredWithdrawalAmount;
        do{
            enteredWithdrawalAmount = sc.nextDouble();
            if(enteredWithdrawalAmount <= 0){
                System.out.println("Enter valid withdrawal amount");
            }
        }while(enteredWithdrawalAmount < 0);

        if(fetchedAccount.getBankBalance() < enteredWithdrawalAmount){
            throw new InsufficientFundsException("====Insufficient bank balance====");
        }
        fetchedAccount.setBankBalance(fetchedAccount.getBankBalance() - enteredWithdrawalAmount);
        System.out.println("Account withdrawal successful!!!");
    }

    static void depositAmount(Bank bank, Account fetchedAccount){
        System.out.println("Enter Card No");
        String enteredCardNo = sc.next();
        Card fetchedCard = fetchedAccount.getCard();
        if(!fetchedCard.getCardNo().equals(enteredCardNo)){
            System.out.println("===Wrong card number===");
            return;
        }
        System.out.println("Enter Pin for the card");
        int enteredPin = sc.nextInt();
        if(!(enteredPin == fetchedCard.getPin())){
            System.out.println("Wrong pin");
            return;
        }
        System.out.println("Enter Amount to deposit");
        double enteredDepositAmount;
        do{
            enteredDepositAmount = sc.nextDouble();
            if(enteredDepositAmount <= 0){
                System.out.println("Enter valid withdrawal amount");
            }
        }while(enteredDepositAmount < 0);

        fetchedAccount.setBankBalance(fetchedAccount.getBankBalance() + enteredDepositAmount);
        System.out.println("Account deposit successful!!!");
    }

    static void showBankList(){
        for(int i=0; i< bankList.size(); i++){
            System.out.println(i+1 +" "+bankList.get(i));
        }
    }

    static void showBankAccounts(){
        System.out.println("select the bank account");
        showBankList();
        int selectedBank = sc.nextInt()-1;
        bankList.get(selectedBank).displaySelfDetails();
    }

}
