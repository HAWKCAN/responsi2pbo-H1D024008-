public class KapalEksplorasi extends KendaraanGalaksi {
    private int modulScan;

    KapalEksplorasi(String namaKendaraan, int kapasitasPenumpang, int modulScan) {
        super(namaKendaraan, kapasitasPenumpang);
        this.modulScan = modulScan;
    }
    @Override
    void aktifkanMesin() {
        if (getLevelEnergi() < 15) {
            System.out.println("Energi tidak mencukupi untuk memulai ekspedisi!");
        } else {
            System.out.println("Kapal eksplorasi siap berangkat!");
        }
    }

    @Override
    void jelajah(int jarak) {
        int konsumsiEnergi = jarak * 2;
        if (getLevelEnergi() < konsumsiEnergi) {
            System.out.println("Energi tidak mencukupi untuk menjelajah sejauh " + jarak + " km.");
        } else {
            int energi =setLevelEnergi(getLevelEnergi() - konsumsiEnergi);
            System.out.println("Kapal eksplorasi menjelajah sejauh " + jarak + " km.");
        }
    }   
    @Override
    void isiEnergi(int jumlah) {
        int energi = setLevelEnergi(getLevelEnergi() + jumlah);
        System.out.println("Mengisi energi kapal eksplorasi sebesar " + jumlah + "%. Level energi sekarang: " + energi + "%.");
    }   

    void scanPlanet(String namaPlanet) {
        System.out.println("Melakukan scan pada planet " + namaPlanet + " dengan modul level " + modulScan + ".");
    }   


}
