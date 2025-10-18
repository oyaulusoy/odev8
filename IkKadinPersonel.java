package labaKurs;
import java.time.LocalDate;

public class IkKadinPersonel extends IkPersonel {
    public IkKadinPersonel(String ad, String soyad, LocalDate dogumTarihi) {
        super(ad, soyad, dogumTarihi);
    }

    @Override
    public int emekliligeKalanYil() {
        int kalan = 60 - getYas();
        return Math.max(kalan, 0);
    }
}

