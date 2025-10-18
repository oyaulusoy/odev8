package labaKurs;
    import java.time.LocalDate;

    public class IkErkekPersonel extends IkPersonel {
        public IkErkekPersonel(String ad, String soyad, LocalDate dogumTarihi) {
            super(ad, soyad, dogumTarihi);
        }

        @Override
        public int emekliligeKalanYil() {
            int kalan = 65 - getYas();
            return Math.max(kalan, 0);
        }
    }

