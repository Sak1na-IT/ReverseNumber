package payment;

import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args){
        Payment CardPayment = new CardPayment();
        Payment CryptoPayment = new CryptoPayment();
        CardPayment.proccess();
        CryptoPayment.proccess();
    }
}
