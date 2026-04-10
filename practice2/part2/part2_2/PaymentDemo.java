package part2.part2_2;

sealed interface PaymentMethod permits CreditCard, BankTransfer, CryptoWallet {
    String process(double amount);
    double fee(double amount);
}

record CreditCard(String cardNumber, String holder) implements PaymentMethod {
    @Override
    public String process(double amount) {
        String last4 = cardNumber.substring(cardNumber.length() - 4);
        return String.format("Оплата картой *%s: %.0f руб.", last4, amount);
    }

    @Override
    public double fee(double amount) {
        return amount * 0.02;
    }
}

record BankTransfer(String bankName, String iban) implements PaymentMethod {
    @Override
    public String process(double amount) {
        return String.format("Перевод через %s: %.0f руб.", bankName, amount);
    }

    @Override
    public double fee(double amount) {
        return 50;
    }
}

record CryptoWallet(String address, String currency) implements PaymentMethod {
    @Override
    public String process(double amount) {
        return String.format("Криптоплатёж (%s): %.0f руб.", currency, amount);
    }

    @Override
    public double fee(double amount) {
        return amount * 0.015;
    }
}

class PaymentProcessor {
    public static void describe(PaymentMethod pm) {
        switch (pm) {
            case CreditCard cc -> System.out.printf("  Карта: *%s, держатель: %s%n",
                    cc.cardNumber().substring(cc.cardNumber().length() - 4), cc.holder());
            case BankTransfer bt -> System.out.printf("  Банк: %s, IBAN: %s%n",
                    bt.bankName(), bt.iban());
            case CryptoWallet cw -> System.out.printf("  Кошелёк: %s, валюта: %s%n",
                    cw.address(), cw.currency());
        }
    }
}

public class PaymentDemo {
    public static void main(String[] args) {
        PaymentMethod[] payments = {
            new CreditCard("4111222233334444", "Иван Петров"),
            new BankTransfer("Сбербанк", "RU1234567890"),
            new CryptoWallet("0xABC123", "BTC")
        };

        double amount = 10000;
        for (PaymentMethod pm : payments) {
            System.out.println(pm.process(amount));
            System.out.printf("  Комиссия: %.2f руб.%n", pm.fee(amount));
            PaymentProcessor.describe(pm);
            System.out.println();
        }
    }
}
