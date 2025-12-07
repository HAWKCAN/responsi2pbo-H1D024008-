
class Manajer extends Karyawan {
    double Tunjangan;

    Manajer(String Nama, double GajiPokok, double Tunjangan) {
        super(Nama, GajiPokok);
        this.Tunjangan = Tunjangan;
    }

    @Override
    void tampilInfo() {
        super.tampilInfo();
        System.out.println(" | Tunjangan: " + Tunjangan );
        System.out.println("Total Pendapata: " + (GajiPokok + Tunjangan));
        
    }
}