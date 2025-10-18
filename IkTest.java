package labaKurs;

import java.time.LocalDate;

public class IkTest {
    public static void main(String[] args) {

        IkPersonel lider = new IkErkekPersonel("Ahmet", "Yılmaz", LocalDate.of(1985, 5, 12));
        IkDepartmani yazilim = new IkDepartmani("Yazılım", lider);

        IkPersonel p1 = new IkKadinPersonel("Ayşe", "Demir", LocalDate.of(1990, 3, 5));
        IkPersonel p2 = new IkErkekPersonel("Mehmet", "Can", LocalDate.of(1995, 10, 20));

        yazilim.personelEkle(p1);
        yazilim.gorevEkle("Veritabanı optimizasyonu");
        yazilim.personelEkle(p2);
        yazilim.gorevEkle("Mobil uygulama tasarımı");

        yazilim.departmanBilgisiYazdir();

        yazilim.gorevTamamla("Veritabanı optimizasyonu");

        System.out.println("\n--- Emeklilik Durumu ---");
        System.out.println(lider + " → Kalan yıl: " + lider.emekliligeKalanYil());
        System.out.println(p1 + " → Kalan yıl: " + p1.emekliligeKalanYil());
        System.out.println(p2 + " → Kalan yıl: " + p2.emekliligeKalanYil());
    }
}
