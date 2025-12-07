class UjiPengguna {
    public static void main(String[] args) {
        Pengguna user1 = new Pengguna();
        user1.Umur = 25;
        user1.Berat = 60; 
        user1.Tinggi = 170; //dalam cm

        user1.tampilInfo();
        System.out.println("====================================");
        System.out.println("Demonstrasi Konstanta Final");
        System.out.println("Faktor Aktivitas: " + user1.faktorAktivitas);

        // user1.faktorAktivitas = 1.5; 
    }
}