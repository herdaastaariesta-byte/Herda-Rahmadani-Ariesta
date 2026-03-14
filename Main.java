
public class Main{
    public static void main(String[] args) {

        //OBJEK KATEGORI
        Kategori ktgr1 = new Kategori();
        ktgr1.namaKategori ="Teknologi";

        Kategori ktgr2 = new Kategori();
        ktgr2.namaKategori ="Filsafat";

        Kategori ktgr3  = new Kategori();
        ktgr3.namaKategori ="Sejarah";

        Kategori ktgr4 = new Kategori();
        ktgr4.namaKategori ="Agama";

        Kategori ktgr5 = new Kategori();
        ktgr5.namaKategori ="Psikologi";

        Kategori ktgr6 = new Kategori();
        ktgr6.namaKategori ="Politik";
        
        Kategori ktgr7 = new Kategori();
        ktgr7.namaKategori ="Fiksi";


        //OBJEK NAMA PENULIS
        Penulis pnls1 = new Penulis();
        pnls1.namaPenulis = "Dida";

        Penulis pnls2 = new Penulis();
        pnls2.namaPenulis = "Jannah";

        Penulis pnls3 = new Penulis();
        pnls3.namaPenulis = "Kibo";

        Penulis pnls4 = new Penulis();
        pnls4.namaPenulis = "Gani";

        Penulis pnls5 = new Penulis();
        pnls5.namaPenulis = "Bina";

        Penulis pnls6 = new Penulis();
        pnls6.namaPenulis = "Heta";


        //OBJEK BUKU KATEGORI TEKNOLOGI
        Buku bk1 = new Buku("Code Java",2021,"Hitam",ktgr1,pnls1);
        Buku bk2 = new Buku("Python",2022,"Biru",ktgr1,pnls2);
        Buku bk3 = new Buku("Masa Depan",2023,"Pink",ktgr1,pnls3);
        Buku bk4 = new Buku("Website",2024,"Hijau",ktgr1,pnls4);
        Buku bk5 = new Buku("Jaringan",2025,"Kuning",ktgr1,pnls5);

       System.out.println("KATEGORI : TEKNOLOGI ");
       System.out.println("Judul : " + bk1.judulBuku +",Tahun " + bk1.tahun + ",Warna : " + bk1.warnaBuku +",Penulis : " + bk1.penulis.namaPenulis);
       System.out.println("Judul : " + bk2.judulBuku +",Tahun " + bk2.tahun + ",Warna : " + bk2.warnaBuku +",Penulis : " + bk2.penulis.namaPenulis);
       System.out.println("Judul : " + bk3.judulBuku +",Tahun " + bk3.tahun + ",Warna : " + bk3.warnaBuku +",Penulis : " + bk3.penulis.namaPenulis);
       System.out.println("Judul : " + bk4.judulBuku +",Tahun " + bk4.tahun + ",Warna : " + bk4.warnaBuku +",Penulis : " + bk4.penulis.namaPenulis);
       System.out.println("Judul : " + bk5.judulBuku +",Tahun " + bk5.tahun + ",Warna : " + bk5.warnaBuku +",Penulis : " + bk5.penulis.namaPenulis);

       //OBJEK BUKU KATEGORI FILSAFAT
        Buku bk6 = new Buku("Bijak Filsafat",2019,"Ungu",ktgr2,pnls1);
        Buku bk7 = new Buku("Logika Dalam Berfikir",2020,"Orange",ktgr2,pnls3);
        Buku bk8 = new Buku("Sejarah Filsafat",2000,"Putih",ktgr2,pnls6);
        Buku bk9 = new Buku("Moral Kehidupan",2024,"Coklat",ktgr2,pnls2);
        Buku bk10 = new Buku("Pengantar Filsafat",2025,"Burgundy",ktgr2,pnls4);

    System.out.println();

       System.out.println("KATEGORI : FILSAFAT");
       System.out.println("Judul : " + bk6.judulBuku +",Tahun " + bk6.tahun + ",Warna : " + bk6.warnaBuku +",Penulis : " + bk6.penulis.namaPenulis);
       System.out.println("Judul : " + bk7.judulBuku +",Tahun " + bk7.tahun + ",Warna : " + bk7.warnaBuku +",Penulis : " + bk7.penulis.namaPenulis);
       System.out.println("Judul : " + bk8.judulBuku +",Tahun " + bk8.tahun + ",Warna : " + bk8.warnaBuku +",Penulis : " + bk8.penulis.namaPenulis);
       System.out.println("Judul : " + bk9.judulBuku +",Tahun " + bk9.tahun + ",Warna : " + bk9.warnaBuku +",Penulis : " + bk9.penulis.namaPenulis);
       System.out.println("Judul : " + bk10.judulBuku +",Tahun " + bk10.tahun + ",Warna : " + bk10.warnaBuku +",Penulis : " + bk10.penulis.namaPenulis);

    System.out.println();
        Buku bk11 = new Buku("Manusia Purba",2018,"Magenta",ktgr3,pnls6);
        Buku bk12 = new Buku("Dinosaurus",2017,"Navy",ktgr3,pnls3);
        Buku bk13 = new Buku("Kera adalah Manusia",2020,"Olive",ktgr3,pnls4);
        Buku bk14 = new Buku("Kehidupan Dunia",2023,"Peach",ktgr3,pnls2);
        Buku bk15 = new Buku("Nomaden",2021,"Gold",ktgr3,pnls1);

        System.out.println("KATEGORI : SEJARAH");
       System.out.println("Judul : " + bk11.judulBuku +",Tahun " + bk11.tahun + ",Warna : " + bk11.warnaBuku +",Penulis : " + bk11.penulis.namaPenulis);
       System.out.println("Judul : " + bk12.judulBuku +",Tahun " + bk12.tahun + ",Warna : " + bk12.warnaBuku +",Penulis : " + bk12.penulis.namaPenulis);
       System.out.println("Judul : " + bk13.judulBuku +",Tahun " + bk13.tahun + ",Warna : " + bk13.warnaBuku +",Penulis : " + bk13.penulis.namaPenulis);
       System.out.println("Judul : " + bk14.judulBuku +",Tahun " + bk14.tahun + ",Warna : " + bk14.warnaBuku +",Penulis : " + bk14.penulis.namaPenulis);
       System.out.println("Judul : " + bk15.judulBuku +",Tahun " + bk15.tahun + ",Warna : " + bk15.warnaBuku +",Penulis : " + bk15.penulis.namaPenulis);

System.out.println();

       Buku bk16 = new Buku("ISLAM",2020,"Sky Blue",ktgr4,pnls3);
        Buku bk17 = new Buku("KRISTEN",2021,"Silver",ktgr4,pnls2);
        Buku bk18 = new Buku("KATOLIK",2025,"Merah",ktgr4,pnls1);
        Buku bk19 = new Buku("HINDU",2005,"Cream",ktgr4,pnls5);
        Buku bk20 = new Buku("BUDHA",2004,"Abu-abu",ktgr4,pnls6);

System.out.println("KATEGORI : AGAMA");
       System.out.println("Judul : " + bk16.judulBuku +",Tahun " + bk16.tahun + ",Warna : " + bk16.warnaBuku +",Penulis : " + bk16.penulis.namaPenulis);
       System.out.println("Judul : " + bk17.judulBuku +",Tahun " + bk17.tahun + ",Warna : " + bk17.warnaBuku +",Penulis : " + bk17.penulis.namaPenulis);
       System.out.println("Judul : " + bk18.judulBuku +",Tahun " + bk18.tahun + ",Warna : " + bk18.warnaBuku +",Penulis : " + bk18.penulis.namaPenulis);
       System.out.println("Judul : " + bk19.judulBuku +",Tahun " + bk19.tahun + ",Warna : " + bk19.warnaBuku +",Penulis : " + bk19.penulis.namaPenulis);
       System.out.println("Judul : " + bk20.judulBuku +",Tahun " + bk20.tahun + ",Warna : " + bk20.warnaBuku +",Penulis : " + bk20.penulis.namaPenulis);

       System.out.println();
        Buku bk21 = new Buku("Kepribadian",2019,"Amber",ktgr5,pnls1);
        Buku bk22 = new Buku("Sosial",2018,"Crimson",ktgr5,pnls3);
        Buku bk23 = new Buku("KATOLIK",2017,"Mint",ktgr5,pnls6);
        Buku bk24 = new Buku("Mental Health",2016,"Plum",ktgr5,pnls2);
        Buku bk25 = new Buku("Motivasi Diri",2015,"Aqua",ktgr5,pnls4);

System.out.println("KATEGORI : PSIKOLOGI");
       System.out.println("Judul : " + bk21.judulBuku +",Tahun " + bk21.tahun + ",Warna : " + bk21.warnaBuku +",Penulis : " + bk21.penulis.namaPenulis);
       System.out.println("Judul : " + bk22.judulBuku +",Tahun " + bk22.tahun + ",Warna : " + bk22.warnaBuku +",Penulis : " + bk22.penulis.namaPenulis);
       System.out.println("Judul : " + bk23.judulBuku +",Tahun " + bk23.tahun + ",Warna : " + bk23.warnaBuku +",Penulis : " + bk23.penulis.namaPenulis);
       System.out.println("Judul : " + bk24.judulBuku +",Tahun " + bk24.tahun + ",Warna : " + bk24.warnaBuku +",Penulis : " + bk24.penulis.namaPenulis);
       System.out.println("Judul : " + bk25.judulBuku +",Tahun " + bk25.tahun + ",Warna : " + bk25.warnaBuku +",Penulis : " + bk25.penulis.namaPenulis);

        Buku bk26 = new Buku("Politik Indonesia",2020,"Lilac",ktgr6,pnls6);
        Buku bk27 = new Buku("Politik Global",2022,"Charcoal",ktgr6,pnls5);
        Buku bk28 = new Buku("Pemerintahan Dunia",2023,"Beige",ktgr6,pnls4);
        Buku bk29 = new Buku("Kebijakan Politik",2021,"Taupe",ktgr6,pnls1);
        Buku bk30 = new Buku("Cara Berpolitik!",2019,"Coral",ktgr6,pnls3);

    System.out.println();
       System.out.println("KATEGORI : POLITIK");
       System.out.println("Judul : " + bk26.judulBuku +",Tahun " + bk26.tahun + ",Warna : " + bk26.warnaBuku +",Penulis : " + bk26.penulis.namaPenulis);
       System.out.println("Judul : " + bk27.judulBuku +",Tahun " + bk27.tahun + ",Warna : " + bk27.warnaBuku +",Penulis : " + bk27.penulis.namaPenulis);
       System.out.println("Judul : " + bk28.judulBuku +",Tahun " + bk28.tahun + ",Warna : " + bk28.warnaBuku +",Penulis : " + bk28.penulis.namaPenulis);
       System.out.println("Judul : " + bk29.judulBuku +",Tahun " + bk29.tahun + ",Warna : " + bk29.warnaBuku +",Penulis : " + bk29.penulis.namaPenulis);
       System.out.println("Judul : " + bk30.judulBuku +",Tahun " + bk30.tahun + ",Warna : " + bk30.warnaBuku +",Penulis : " + bk30.penulis.namaPenulis);

        Buku bk31 = new Buku("Malin Kundang",2019,"Cerulean",ktgr7,pnls2);
        Buku bk32 = new Buku("Sang Pemimpi",2017,"Vermilion",ktgr7,pnls5);
        Buku bk33 = new Buku("Peri dan Manusia",2021,"Zaffre",ktgr7,pnls6);
        Buku bk34 = new Buku("Pangeran Cilik",2016,"Ice Blue",ktgr7,pnls2);
        Buku bk35 = new Buku("Singa Berbicara",2018,"Fuchsia",ktgr7,pnls1);

    System.out.println();
       System.out.println("KATEGORI : FIKSI");
       System.out.println("Judul : " + bk31.judulBuku +",Tahun " + bk31.tahun + ",Warna : " + bk31.warnaBuku +",Penulis : " + bk31.penulis.namaPenulis);
       System.out.println("Judul : " + bk32.judulBuku +",Tahun " + bk32.tahun + ",Warna : " + bk32.warnaBuku +",Penulis : " + bk32.penulis.namaPenulis);
       System.out.println("Judul : " + bk33.judulBuku +",Tahun " + bk33.tahun + ",Warna : " + bk33.warnaBuku +",Penulis : " + bk33.penulis.namaPenulis);
       System.out.println("Judul : " + bk34.judulBuku +",Tahun " + bk34.tahun + ",Warna : " + bk34.warnaBuku +",Penulis : " + bk34.penulis.namaPenulis);
       System.out.println("Judul : " + bk35.judulBuku +",Tahun " + bk35.tahun + ",Warna : " + bk35.warnaBuku +",Penulis : " + bk35.penulis.namaPenulis);

    }
}