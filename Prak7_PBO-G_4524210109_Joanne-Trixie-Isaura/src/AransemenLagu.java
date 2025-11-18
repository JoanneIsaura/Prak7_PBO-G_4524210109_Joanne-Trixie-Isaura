import java.util.ArrayList;
import java.util.List;

public class AransemenLagu {

    private String judulLagu;
    private List<Instrumen> daftarInstrumen = new ArrayList<>();

    public AransemenLagu(String judulLagu) {
        this.judulLagu = judulLagu;
    }

    // Membuat instrumen menggunakan anonymous class
    public void aturAransemen() {

        // Piano
        Instrumen piano = new Instrumen() {
            private final int tempo = 80;
            private final String gaya = "melodi lembut";

            @Override
            public void mainkan(String judulLagu) {
                System.out.println("Piano memainkan \"" + judulLagu + "\" dengan "
                        + gaya + " dan tempo " + tempo + " BPM.");
            }
        };
        daftarInstrumen.add(piano);

        // Gitar
        Instrumen gitar = new Instrumen() {
            private final int tempo = 120;
            private final String gaya = "ritme cepat";

            @Override
            public void mainkan(String judulLagu) {
                System.out.println("Gitar memainkan \"" + judulLagu + "\" dengan "
                        + gaya + " dan tempo " + tempo + " BPM.");
            }
        };
        daftarInstrumen.add(gitar);

        // Drum
        Instrumen drum = new Instrumen() {
            private final int tempo = 100;
            private final String gaya = "ketukan dinamis";

            @Override
            public void mainkan(String judulLagu) {
                System.out.println("Drum memainkan \"" + judulLagu + "\" dengan "
                        + gaya + " dan tempo " + tempo + " BPM.");
            }
        };
        daftarInstrumen.add(drum);
    }

    // Menjalankan semua instrumen
    public void mainkanSemua() {
        for (Instrumen i : daftarInstrumen) {
            i.mainkan(judulLagu);
        }
    }

    // Method improvisasi
    public void improvisasi(Instrumen instrumen, String info) {
        instrumen.mainkan(judulLagu + " (" + info + ")");
    }
}