public class UjiGalaksi {
    public static void main(String[] args) {

        KendaraanGalaksi pesawat = new PesawatTempur("Astra-Fury", 2, 8);
        KendaraanGalaksi kapal = new KapalEksplorasi("Voyager X", 10, 4);

        System.out.println("===  PESAWAT TEMPUR ===");
        pesawat.aktifkanMesin();
        pesawat.jelajah(10);
        pesawat.jelajah(30);
        ((PesawatTempur) pesawat).tembakRudal(3);
        pesawat.tampilStatus();

        System.out.println("\n===  KAPAL EKSPLORASI ===");
        kapal.aktifkanMesin();
        kapal.jelajah(15);
        ((KapalEksplorasi) kapal).scanPlanet("Kepler-442b");
        kapal.tampilStatus();   


    }
}
