
public class ProgrammerMagang implements KaryawanKontrak, AksesSistem {
    String nama;
    double gajiPerJam;
    String pinRahasia;
    boolean sedangLogin;

    ProgrammerMagang(String nama, double gajiPerJam, String pinRahasia) {
        this.nama = nama;
        this.gajiPerJam = gajiPerJam;
        this.pinRahasia = pinRahasia;
        this.sedangLogin = false;
    }


    @Override
  public double hitungGaji (int jamKerja) {
        double gaji = jamKerja * gajiPerJam;
    System.out.println("Gaji untuk " + jamKerja + " jam kerja adalah: " + gaji);
        return gaji;
    }

    @Override
    public  void perpanjangKontrak(int durasiBulan) {
        System.out.println("Kontrak diperpanjang selama " + durasiBulan + " bulan.");
    }

    @Override
   public String getStatusCuti() {
        return "status cuti: Tersedia 5 hari";
    }


    @Override
   public void login(String pin) {
        if (pin.equals(pinRahasia)) {
            sedangLogin = true;
            System.out.println("Login berhasil. selamat datang, " + nama );
        } else {
            System.out.println("Login gagal. PIN salah.");
        }
    }

    @Override
   public void logout() {
        sedangLogin = false;
        System.out.println(nama+"berhasil Logout.");
    }

    @Override
   public String getRoleAkses() {
        return "Magang IT";
    }

    

    

   
}