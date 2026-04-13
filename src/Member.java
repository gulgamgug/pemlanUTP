abstract class Member {
    protected String id, nama;
    protected int saldo;  

    public Member(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    public void topUp(int jumlah) {
        this.saldo += jumlah;
        System.out.printf("Saldo %s: %d\n", id, this.saldo);
    }

    public int getSaldo() {
        return this.saldo;
    }

    public String getId(){
        return this.id;
    } 

    public String getInfo() {
        return "ID: " + id + ", Nama: " + nama + ", Saldo: " + saldo;
    }

    public int buy(String layanan, int sesi) {
        final int cardio = 20000;
        final int yoga = 25000;
        final int pTraining = 40000;
        if (layanan.equals("cardio")) {
            return cardio * sesi;
        } else if (layanan.equals("yoga")) {
            return yoga * sesi;
        } else if (layanan.equals("personal_training")) {
            return pTraining * sesi;
        } else {
            System.out.println("Layanan tidak valid");
            return 0;
        }
    }

    abstract int hitungPembayaran(int hargadasar, int sesi);
}