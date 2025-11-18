public class Main {
    public static void main(String[] args) {

        AransemenLagu aransemen = new AransemenLagu("Pancasila");

        // Buat aransemen
        aransemen.aturAransemen();

        System.out.println("=== Aransemen Normal ===");
        aransemen.mainkanSemua();

        // Contoh improvisasi
        Instrumen biolaImprovisasi = new Instrumen() {
            @Override
            public void mainkan(String judulLagu) {
                System.out.println("Biola improvisasi memainkan \"" + judulLagu
                        + "\" dengan nada tinggi dan tempo 90 BPM.");
            }
        };

        System.out.println("\n=== Improvisasi ===");
        aransemen.improvisasi(biolaImprovisasi, "Nada tinggi, Tempo 90 BPM");
    }
}