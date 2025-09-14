package class_task;

import java.util.HashMap;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Cümləni daxil edin:");
        String cumle = scanner.nextLine();
        cumle = cumle.toLowerCase();
        cumle = cumle.replaceAll("[,\\.?!><//]", "");

        String[] sozler = cumle.split(" ");

        //salam SALAm necesiz necesiz hello java


        HashMap<String, Integer> tekrarsizSozler = new HashMap<>();
        // sozler ={salam,salam,necesiz,necesiz,hello,java}
        //{salam = 2},{necesiz=2} {hello = 1} {hello = 1}
        for (String soz : sozler) {

            tekrarsizSozler.put(soz, tekrarsizSozler.getOrDefault(soz, 0) + 1);
        }
        System.out.println("Sözlərin təkrarlanma sayi:");
        for (HashMap.Entry<String, Integer> element : tekrarsizSozler.entrySet()) {
            System.out.println("Söz: '" + element.getKey() + "', Sayı: " + element.getValue());
        }
    }
}
