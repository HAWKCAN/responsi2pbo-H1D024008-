class Karyawan {
    String Nama;
    double GajiPokok;

    Karyawan(String Nama, double GajiPokok) {
        this.Nama = Nama;
        this.GajiPokok = GajiPokok;
    }

    
    
    // Method untuk menampilkan informasi dasar karyawan
    void tampilInfo() {
        System.out.print("Nama: " + Nama +" | ");
        System.out.print("Gaji Pokok: " + GajiPokok  );
        
    }
}