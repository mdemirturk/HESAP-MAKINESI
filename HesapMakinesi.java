import java.util.Scanner;

public class HesapMakinesi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double sayi1, sayi2, sonuc;
        char islem;

        System.out.print("Birinci sayıyı girin: ");
        sayi1 = scanner.nextDouble();

        System.out.print("Yapmak istediğiniz işlemi girin (+, -, *, /): ");
        islem = scanner.next().charAt(0);

        System.out.print("İkinci sayıyı girin: ");
        sayi2 = scanner.nextDouble();

        switch (islem) {
            case '+':
                sonuc = sayi1 + sayi2;
                System.out.println("Sonuç: " + sonuc);
                break;
            case '-':
                sonuc = sayi1 - sayi2;
                System.out.println("Sonuç: " + sonuc);
                break;
            case '*':
                sonuc = sayi1 * sayi2;
                System.out.println("Sonuç: " + sonuc);
                break;
            case '/':
                if (sayi2 != 0) {
                    sonuc = sayi1 / sayi2;
                    System.out.println("Sonuç: " + sonuc);
                } else {
                    System.out.println("Hata: Bir sayı sıfıra (0) bölünemez!");
                }
                break;
            default:
                System.out.println("Hata: Geçersiz bir işlem operatörü girdiniz!");
                break;
        }
        
        scanner.close();
    }
}