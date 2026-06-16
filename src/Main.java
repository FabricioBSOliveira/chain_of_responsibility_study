//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void  main(String[] args){
        BankTeller bankTeller = new BankTeller();
        BankManager bankManager = new BankManager();
        BankDirector bankDirector =  new BankDirector();
        BankCEO bankCEO = new BankCEO();

        bankTeller.setSuccessor(bankManager);
        bankManager.setSuccessor(bankDirector);
        bankDirector.setSuccessor(bankCEO);

        double usedCreditCreditAmount = 100;
        bankTeller.handleRequest(usedCreditCreditAmount);

        double usedCreditAmountForManager = 10000;
        bankTeller.handleRequest(usedCreditAmountForManager);

        double usedCreditAmountForDirector = 100000;

        bankTeller.handleRequest(usedCreditAmountForDirector);

        double usedCreditAmountForCEO = 1000000;

        bankTeller.handleRequest(usedCreditAmountForCEO);

    }
}
