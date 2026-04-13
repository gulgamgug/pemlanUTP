import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GymSystem gymJalanGalunggung = new GymSystem();

        if (input.hasNextInt()) {
            int n = input.nextInt();
            input.nextLine();

            for (int i = 0; i < n; i++) {
                String line = input.nextLine();
                String[] kata = line.split(" ");
                String prompt = kata[0];

                switch (prompt) {
                    case "ADD" :
                        gymJalanGalunggung.addMember(kata[1], kata[2], kata[3]);
                        break;
                    case "TOPUP" :
                        gymJalanGalunggung.topUp(kata[1], Integer.parseInt(kata[2]));
                        break;
                    case "BUY" :
                        gymJalanGalunggung.buy(kata[1], kata[2], Integer.parseInt(kata[3]));
                        break;
                    case "CHECK" :
                        gymJalanGalunggung.check(kata[1]);
                        break;
                    case "COUNT" :
                        System.out.println("Total member: "+ gymJalanGalunggung.count());
                        break;
                }
            }
        }
    }
}
