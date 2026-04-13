public class Vip extends Member {
    public Vip(String id, String nama) {
        super(id, nama);
    }

    @Override
    public int hitungPembayaran(int hargadasar, int sesi) {
        int subtotal = hargadasar;
        if (sesi > 5 ) {
            subtotal = hargadasar * 75/100; //10 persen ditambah 15 persen. di soal tulisnanya harga dasar jd takm asymsikan yo wes ngene iki   
        }                                   //eh jan e yo iso luwih simpel tapi yawes lah ya
        if (subtotal < 0) {
            subtotal = 0;
        }
        int pajak = subtotal * 105/100;
        return pajak;
    }
    
}