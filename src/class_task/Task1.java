package class_task;

import java.util.HashMap;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        // Şəhər adları və əhalisi üçün HashMap yaradırıq
        HashMap<String, Integer> seherler = new HashMap<>();

        seherler.put("baki", 2300000);
        seherler.put("gence", 335000);
        seherler.put("sumqayit", 350000);
        seherler.put("lenkeran", 226000);
        seherler.put("seki", 185000);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nƏhalisini bilmək istədiyiniz şəhərin adını daxil edin (Çıxış üçün 'cixis' yazın): ");
            String seherAdi = scanner.nextLine();

            if (seherAdi.equalsIgnoreCase("cixis")) {
                System.out.println("Proqram bitdi. Sağ olun!");
                break;
            }

            if (seherler.containsKey(seherAdi)) {
                int ehali = seherler.get(seherAdi);
                System.out.println(seherAdi + " şəhərinin əhalisi: " + ehali);
            } else {
                System.out.println("Xəta: Daxil etdiyiniz şəhər tapılmadı. Zəhmət olmasa, düzgün ad yazın.");
            }
        }

        scanner.close();
    }
}
