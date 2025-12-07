class Member extends Customer {
    int PoinReward;
    String LevelAnggota;

    Member(String NamaLengkap, String Identitas, int Totalbelanja, int PoinReward, String LevelAnggota) {
        super(NamaLengkap, Identitas, Totalbelanja);
        this.PoinReward = PoinReward;
        this.LevelAnggota = LevelAnggota;
    }
  
    @Override
    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.print("Poin Reward: " + PoinReward + " | ");
        System.out.println("Level Anggota: " + LevelAnggota);
    }
}
