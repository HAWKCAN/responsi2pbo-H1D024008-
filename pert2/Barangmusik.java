class Barangmusik {
        String kodeBarang;
        String namaBarang;
        double harga;
        int stok;


    Barangmusik(String kode, String nama) {
        this.kodeBarang = kode;
        this.namaBarang = nama;
        this.harga = 0.0;
        this.stok = 0;
        
    }
    Barangmusik(String kode, String nama, double harga) {
        this.kodeBarang = kode;
        this.namaBarang = nama;
        this.harga = harga;
        this.stok = 0;
        
    }

    Barangmusik(String kode, String nama, double harga, int stok) {
        this.kodeBarang = kode;
        this.namaBarang = nama;
        this.harga = harga;
        this.stok = stok;
        
    }
    

    
    
    void ubahHarga(double hargaBaru) {
        this.harga = hargaBaru;
        
    }
    
    void tambahStok(int jumlah) {
        this.stok += jumlah;
        
    }

    void tampilInfo() {
        System.out.println(
            "Alat musik " + namaBarang +
            " | Kode: " + kodeBarang +
            " | Harga: Rp " + harga +
            " | Stok: " + stok + " unit"
        );
    }
}