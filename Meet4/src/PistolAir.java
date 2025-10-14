class PistolAir {
    private int wadah;
    private final int konsumsi = 10;

    public PistolAir() {
        wadah = 0;
    }

    public void mengambil(int ambilMl) {
        if (ambilMl <= 0) {
            System.out.println("Jumlah ambil harus > 0 ml.");
            return;
        }
        wadah += ambilMl;
        System.out.println("Mengambil " + ambilMl + " ml. Isi sekarang: " + wadah + " ml.");
    }

    public void menembak(int tembak) {
        if (tembak <= 0) {
            System.out.println("Jumlah tembakan harus > 0.");
            return;
        }
        int butuh = tembak * konsumsi;

        if (wadah < butuh) {
            int bisa = wadah / konsumsi;
            if (bisa == 0) {
                System.out.println("Air tidak cukup. Isi ulang dulu.");
                return;
            }
            System.out.println("Air kurang. Hanya menembak " + bisa + " tembakan.");
            butuh = bisa * konsumsi;
            tembak = bisa;
        }

        wadah -= butuh;
        System.out.println("Menembak " + tembak + " tembakan (" + butuh + " ml). Sisa: " + wadah + " ml.");
    }

    public int getWadah() { return wadah; }
}

