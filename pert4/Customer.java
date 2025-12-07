public class Customer {
    String NamaLengkap;
    String Identitas;
    int Totalbelanja;

    Customer(String NamaLengkap, String Identitas, int Totalbelanja) {
        this.NamaLengkap = NamaLengkap;
        this.Identitas = Identitas;
        this.Totalbelanja = Totalbelanja;
    }

    void tampilkanInfo() {
        System.out.print("Nama Lengkap: " + NamaLengkap + " | ") ;
        System.out.print("Identitas: " + Identitas + " |  ");
        System.out.println("Total Belanja: " + Totalbelanja);
    }
}
