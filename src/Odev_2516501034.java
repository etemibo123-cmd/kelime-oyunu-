import java.util.Random;
import java.util.Scanner;

public class Odev_2516501034 {
    public static void main(String[] args) {
        // En az 6 harfli 10 farkli kelime
        String[] kelimeler = {
                "telefon",
                "fabrika",
                "sandalye",
                "merdiven",
                "kalemlik",
                "kampanya",
                "apartman",
                "muhendis",
                "yazilimci",
                "seyahatci"
        };

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int oyunSayisi = 0;
        String oncekiKelime = "";

        while (oyunSayisi < 5) {
            // Onceki kelimeden farkli olacak sekilde yeni kelime seciliyor
            String kelime = kelimeSec(kelimeler, random);

            while (kelime.equals(oncekiKelime)) {
                kelime = kelimeSec(kelimeler, random);
            }

            oyunSayisi++;
            oncekiKelime = kelime;

            String gercekKelime = kelime.toUpperCase();
            char[] ekran = new char[gercekKelime.length()];

            for (int i = 0; i < ekran.length; i++) {
                ekran[i] = '*';
            }

            ekran[0] = gercekKelime.charAt(0);

            if (gercekKelime.length() == 8 || gercekKelime.length() == 9) {
                ekran[gercekKelime.length() - 1] = gercekKelime.charAt(gercekKelime.length() - 1);
            }

            System.out.println();
            System.out.println("Kelime " + gercekKelime.length() + " harflidir.");
            System.out.println(ekran);

            boolean bildiMi = false;

            for (int hak = 1; hak <= 15; hak++) {
                System.out.print("Bir harf giriniz: ");
                String giris = scanner.nextLine().toUpperCase();

                if (giris.length() != 1 || !Character.isLetter(giris.charAt(0))) {
                    System.out.println("Lutfen sadece bir harf giriniz.");
                    hak--;
                } else {
                    char harf = giris.charAt(0);
                    boolean varMi = false;

                    for (int i = 0; i < gercekKelime.length(); i++) {
                        if (gercekKelime.charAt(i) == harf) {
                            ekran[i] = harf;
                            varMi = true;
                        }
                    }

                    if (varMi) {
                        System.out.println("Kelimenin durumu: " + String.valueOf(ekran));
                    } else {
                        System.out.println("harf yok");
                    }

                    String acilanKelime = String.valueOf(ekran);
                    if (acilanKelime.equals(gercekKelime)) {
                        bildiMi = true;
                        System.out.println("Tebrikler");
                        break;
                    }

                    if (!bildiMi) {
                        System.out.println("Kalan hak: " + (15 - hak));
                    }
                }
            }

            if (!bildiMi) {
                System.out.println("Bilemediniz");
            }

            if (oyunSayisi == 5) {
                System.out.println("En fazla 5 oyun oynayabilirsiniz.");
                break;
            }

            System.out.print("Tekrar oynamak istiyormusunuz(e/h)? ");
            String cevap = scanner.nextLine().toLowerCase();

            if (!cevap.equals("e")) {
                break;
            }
        }

        scanner.close();
    }

    public static String kelimeSec(String[] kelimeler, Random random) {
        int rastgeleSayi = random.nextInt(kelimeler.length);
        return kelimeler[rastgeleSayi];
    }
}
