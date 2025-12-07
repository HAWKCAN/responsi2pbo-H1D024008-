public class PaymentTest {

    public static void main(String[] args) {
        EWalletPayment eWallet = new EWalletPayment("GoPay", 100000, 25000);
        
        System.out.println("Saldo awal: " + eWallet.getBalance());
        eWallet.processPayment();
        System.out.println(eWallet.getPaymentDetails());
        System.out.println("Biaya Transaksi: " + eWallet.getTransactionFee());
            System.out.println("Sisa Saldo: " + eWallet.getBalance());

    }
}
