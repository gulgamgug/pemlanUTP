public class Regular extends Member {
    public Regular(String id, String nama) {
        super(id, nama);
    }

    @Override
    public int hitungPembayaran(int hargadasar, int sesi) {
        int subtotal = hargadasar;
        if (sesi > 5 ) {
            subtotal = hargadasar * 90/100;
        }
        if (subtotal < 0) {
            subtotal = 0;
        }
        int pajak = subtotal * 105/100;
        return pajak;
    }
    
}