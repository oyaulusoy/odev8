package labaKurs;
import java.util.ArrayList;
import java.util.List;
public class IkDepartmani {
    private String ad;
    private IkPersonel takimLideri;
    private List<IkPersonel> personelListesi;
    private List<String> gorevListesi;
    private List<String> tamamlananGorevler;

    public IkDepartmani(String ad, IkPersonel takimLideri) {
        if (takimLideri == null)
            throw new IllegalArgumentException("Her ekibin en az bir takım lideri olmalıdır!");
        this.ad = ad;
        this.takimLideri = takimLideri;
        this.personelListesi = new ArrayList<>();
        this.gorevListesi = new ArrayList<>();
        this.tamamlananGorevler = new ArrayList<>();
    }

    public void takimLideriDegistir(IkPersonel yeniLider) {
        this.takimLideri = yeniLider;
        System.out.println("Yeni takım lideri: " + yeniLider);
    }

    public void personelEkle(IkPersonel p) {
        personelListesi.add(p);
        System.out.println(p + " departmana eklendi.");
    }

    public void personelCikar(IkPersonel p) {
        personelListesi.remove(p);
        System.out.println(p + " departmandan çıkarıldı.");
    }

    public void gorevEkle(String gorev) {
        gorevListesi.add(gorev);
        System.out.println("Görev eklendi: " + gorev);
    }

    public void gorevTamamla(String gorev) {
        if (gorevListesi.contains(gorev)) {
            gorevListesi.remove(gorev);
            tamamlananGorevler.add(gorev);
            System.out.println("Görev tamamlandı: " + gorev);
        } else {
            System.out.println("Görev bulunamadı: " + gorev);
        }
    }

    public void departmanBilgisiYazdir() {
        System.out.println("\n--- Departman Bilgisi ---");
        System.out.println("Departman: " + ad);
        System.out.println("Takım Lideri: " + takimLideri);
        System.out.println("Personeller: " + personelListesi);
        System.out.println("Aktif Görevler: " + gorevListesi);
        System.out.println("Tamamlanan Görevler: " + tamamlananGorevler);
    }
}
