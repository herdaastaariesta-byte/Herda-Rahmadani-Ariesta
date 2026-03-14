public class Buku{
    String judulBuku;
    int tahun;
    String warnaBuku;
    Kategori kategori;
    Penulis penulis;

    public Buku(String judulBuku, int tahun, String warnaBuku, Kategori kategori, Penulis penulis) {
        this.judulBuku = judulBuku;
        this.tahun = tahun;
        this.warnaBuku = warnaBuku;
        this.kategori = kategori;
        this.penulis = penulis;
    }
}