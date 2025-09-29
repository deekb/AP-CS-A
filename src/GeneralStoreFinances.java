public class GeneralStoreFinances {
    public static void main(String[] args) {
        double bankAccountBalance = 18450.0d;
        double cashRegister1Balance = 849.5d;
        double cashRegister2Balance = 426.58d;
        double cashRegister3Balance = 209.01d;
        double safeBalance = 1285.09d;
        double supplier1Debt = 6700.0d;
        double supplier2Debt = 400.0d;
        double supplier3Debt = 10000.0d;
        bankAccountBalance -= (supplier1Debt + supplier2Debt + supplier3Debt);
        System.out.println("Bank Account Remaining Balance: " + bankAccountBalance);

        double totalFromRegisters = cashRegister1Balance + cashRegister2Balance + cashRegister3Balance;
        System.out.println("Money Collected From Registers: " + totalFromRegisters);
        System.out.println("Money in Safe: " + safeBalance);
        System.out.println("Difference: " + (safeBalance - totalFromRegisters));
    }
}
