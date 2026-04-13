import java.util.ArrayList;

public class GymSystem {
    private ArrayList<Member> members = new ArrayList<>();

    public Member findMember(String id) {
        for (Member a : members) {
            if (a.getId().equals(id)) {
                return a;
            }
        }
        return null;
    }
    
    public void addMember(String tipe, String id, String nama) {
        if (findMember(id) != null) {
            System.out.println("Member sudah terdaftar");
            return;
        } 

        if (tipe.equals("REGULER")) {
            members.add(new Regular(id, nama));
            System.out.printf("REGULER %s berhasil ditambahkan\n", id);
        } else if (tipe.equals("VIP")) {
            members.add(new Vip(id, nama));
            System.out.printf("VIP %s berhasil ditambahkan\n", id);
        }
    }

    public void topUp(String id, int junlah) {
        Member targer = findMember(id);
        if (targer == null) {
            System.out.println("Member tidak ditmeukan");
            return;
        }
        targer.topUp(junlah);
    }
    
    public void buy(String id, String layanan, int sesi) {
        Member target = findMember(id);
        if (target == null) {
            System.out.println("Member tidak ditemukan");
            return;        
        }
        int hargadasar = target.buy(layanan, sesi);
        int total = target.hitungPembayaran(hargadasar, sesi);
        if (target.saldo < total) {
            System.out.printf("Saldo %s tidak cukup\n", id);
        } else {
            System.out.printf("Total bayar %s: %d\n", id, total);
            target.saldo -= total;
            System.out.printf("Saldo %s: %d\n", id, target.saldo);
            
        }
    }

    public void check(String id) {
        Member target = findMember(id);
        if (target == null) {
            System.out.println("Member tidak ditemukab");
            return;
        }
        System.out.println(target.getInfo());
    }

    public int count() {
        return this.members.size();
    }

}
