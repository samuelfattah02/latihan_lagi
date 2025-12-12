class sekolah {
private String nama;
private String status;

public sekolah(String nama, String status) {
    this.nama = nama;
    this.status = status;
}

public String getnama(){
    return nama;
}

public String getstatus(){
    return status;
}

public void tampilinfo(){
    System.out.println("Nama: "+getnama());
    System.out.println("Status: "+getstatus());
}

} 

//guru


//siswa

public class pegawai {
    public static void main(String[] args) {
        var guru = new sekolah("Salman", "Guru");
        guru.tampilinfo();
        var  murid = new sekolah("Salman", "Murid");
        murid.tampilinfo();
    }
}