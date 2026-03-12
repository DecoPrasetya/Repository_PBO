public class barang {
    int id;
    String merek;
    int harga;

    public barang(int id, String merek, int harga){
        this.id = id;
        this.merek = merek;
        this.harga = harga;
    }

    public int getId() {
        return id;
    }

    public String getMerek() {
        return merek;
    }

    public int getHarga() {
        return harga;
    }

}
