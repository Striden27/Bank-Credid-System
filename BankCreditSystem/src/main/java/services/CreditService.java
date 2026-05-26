package services;

public class CreditService {


    public static double calculateMonthlyPayment(double amount, double annualRate, int termMonths) {
        if (annualRate == 0) {

            return amount / termMonths;
        }

        double r = annualRate / 12 / 100;
        double pow = Math.pow(1 + r, termMonths);
        return amount * (r * pow) / (pow - 1);
    }

    public static double calculateOverpayment(double monthlyPayment, int termMonths, double amount) {
        return (monthlyPayment * termMonths) - amount;
    }
}
