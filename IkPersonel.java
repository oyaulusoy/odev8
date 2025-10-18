package labaKurs;
import java.time.LocalDate;
import java.time.Period;

public abstract class IkPersonel {
    protected String ad;
    protected String soyad;
    protected LocalDate dogumTarihi;

    public IkPersonel(String ad, String soyad, LocalDate dogumTarihi) {
        this.ad = ad;
        this.soyad = soyad;
        this.dogumTarihi = dogumTarihi;
    }

    public int getYas() {
        return Period.between(dogumTarihi, LocalDate.now()).getYears();
    }

    public abstract int emekliligeKalanYil();

    @Override
    public String toString() {
        return ad + " " + soyad + " (" + getYas() + " yaşında)";
    }
}
