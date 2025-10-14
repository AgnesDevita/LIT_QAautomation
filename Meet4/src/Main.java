public class Main {
    public static void main(String[] args) {
        PistolAir p = new PistolAir();

        p.mengambil(50);
        p.menembak(3);
        p.menembak(5);
        p.mengambil(30);
        System.out.println("Sisa akhir: " + p.getWadah() + " ml.");
    }
}