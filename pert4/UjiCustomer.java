public class UjiCustomer {
    public static void main(String[] args) {
        Customer Cust1 = new Customer ("Budi Santoso","CST-001", 500000);
        Member Mem1 = new Member ("Siti Aminah", "MBR-110", 1250000,240,"Gold");

        System.out.println("=== Data Pelanggan Belanjaku ===");
        System.out.println("status : customer biasa");
        Cust1.tampilkanInfo();
        System.out.println("\n");

        System.out.println("status : member" );
        Mem1.tampilkanInfo();       


    }
}
