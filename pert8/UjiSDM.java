public class UjiSDM {
    public static void main(String[] args) {


        ProgrammerMagang PM =new ProgrammerMagang("Andi", 50000.0, "1234");
        PM.hitungGaji(160);
        System.out.println(PM.getStatusCuti());
        PM.login("9999");
        PM.login("1234");
        System.out.println("Role Akses: "+ PM.getRoleAkses());
        PM.perpanjangKontrak(6);
        PM.logout();


    }
}