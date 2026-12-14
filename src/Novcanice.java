import java.util.Locale;
import java.util.Scanner;

public class Novcanice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] apoeni = {
                500, 200, 100, 50, 20, 10, 5,
                2, 1, 0.50, 0.20, 0.10, 0.05, 0.02, 0.01};

        int[] brojac = new int[apoeni.length];

        System.out.print("Unesite iznos u eurima koji treba uzvratiti: ");
        String unos = sc.nextLine().trim().replace(',', '.');
        double iznos = Double.parseDouble(unos);

        long preostaloCenti = Math.round(iznos * 100);

        for (int i = 0; i < apoeni.length; i++) {
            long apoenCenti = Math.round(apoeni[i] * 100);

            if (preostaloCenti >= apoenCenti) {
                brojac[i] = (int) (preostaloCenti / apoenCenti);
                preostaloCenti = preostaloCenti % apoenCenti;
            }
        }

        System.out.println("Morate uzvratiti:");
        for (int i = 0; i < apoeni.length; i++) {
            if (brojac[i] > 0) {
                if (apoeni[i] == Math.floor(apoeni[i])) {
                    System.out.printf(Locale.US, "- %d*%d%n", brojac[i], (int) apoeni[i]);
                } else {
                    System.out.printf(Locale.US, "- %d*%.2f%n", brojac[i], apoeni[i]);
                }
            }
        }

        sc.close();
    }
}