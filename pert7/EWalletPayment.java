public class EWalletPayment implements PaymentMethod {

    String NamaLayanan;
    double NominalTransaksi;
    double Saldo;

    EWalletPayment(String namaLayanan, double saldo, double nominalTransaksi) {
        this.NamaLayanan = namaLayanan;
        this.Saldo = saldo;
        this.NominalTransaksi = nominalTransaksi;
    }
    @Override
    public void processPayment() {
        if (Saldo >= NominalTransaksi) {
            Saldo -= (NominalTransaksi + getTransactionFee());
            System.out.println("melakukan Pembayaran sebesar " + NominalTransaksi +"\n" );
        } else {
            System.out.println("Pembayaran gagal: Saldo tidak mencukupi.");
        }
    }
    @Override
    public String getPaymentDetails() {
        return "Detail Pembayaran:\nLayanan: " + NamaLayanan + ", Dengan Nominal Transaksi: " + NominalTransaksi;  }
    @Override
    public double getTransactionFee() {
        return  NominalTransaksi * 0.02; 
    }
    @Override
    public double getBalance() {
        return Saldo;
    }
}
