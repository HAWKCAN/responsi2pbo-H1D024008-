class Pengguna {
    int Umur;
    double Tinggi; // dalam meter
    double Berat;  // dalam kilogram
    final double faktorAktivitas = 1.2; 

    
    double hitungBMI(double Berat,Double Tinggi) {
        return Berat / ((Tinggi/100) * (Tinggi/100) );

    }

    void tampilKategori() {
        double bmi = hitungBMI(Berat, Tinggi);
        if (bmi < 18.5) {
            System.out.println("Kategori: Kurus");
        } else if (bmi >= 18.5 && bmi < 25) {
            System.out.println("Kategori: Normal");
        } else if (bmi >= 25)  {
            System.out.println("Kategori: Obesitas");
        }
    }

    double hitungKalori(Double Berat) {
       return Berat * faktorAktivitas * 10;
    }

    void tampilInfo() {

        System.out.println("=== Informasi Kesehatan Pengguna ===");
        System.out.println("Umur: " + Umur + " tahun");
          System.out.println("Berat: " + Berat + " kg");
        System.out.println("Tinggi: " + Tinggi + " cm");
        System.out.println("NILAI BMI: " + hitungBMI(Berat, Tinggi));
        tampilKategori();
        System.out.println("Kebutuhan Kalori Harian: " + hitungKalori(Berat) + " kalori");



    }
}