public abstract class KendaraanGalaksi {
    private String nama ;
    private int energi;
     private int kapasitasPenumpang;


    KendaraanGalaksi(String namaKendaraa, int kapasitasPenumpang) {
        this.nama = namaKendaraa;
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.energi = 100;
    }

    String getNamaKendaraan() {
        return nama;
    }   
    int getLevelEnergi() {
        return energi;
    }
    int getKapasitasPenumpang() {
        return kapasitasPenumpang;
    }   

    int setLevelEnergi(int energiBaru) {
        this.energi = energiBaru;
        return energi;
    }

    final void tampilStatus(){
    System.out.println(nama + " | Energi: " + energi + "% | Kapasitas: " + kapasitasPenumpang + " awak");
    }


    abstract void aktifkanMesin();

    abstract void jelajah(int jarak);

    abstract void isiEnergi(int jumlah);
}
