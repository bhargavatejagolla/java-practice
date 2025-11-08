import java.util.*;
import java.io.*;

public class PhoneDictionary {
    public static void main(String[] args) {
        try {
            FileInputStream fs = new FileInputStream("C:\\Users\\bharg\\OneDrive\\Documents\\java things\\internalpractice\\phoneno.txt");
            Scanner sc = new Scanner(fs).useDelimiter("\\s+");
            Hashtable<String, String> ht = new Hashtable<String, String>();
            String[] arrayList;
            String a;
            System.out.println("Welcome to CMRCET");
            System.out.println("Student Phone nos are");
            while (sc.hasNext()) {
                a = sc.nextLine();
                arrayList = a.split("\\s+");
                ht.put(arrayList[0], arrayList[1]);
                System.out.println(arrayList[0] + ":" + arrayList[1]);
            }
            System.out.println("Welcome to CMRCET");
            System.out.println("MENU");
            System.out.println("1.Search by name");
            System.out.println("2.Search by mobile");
            System.out.println("3.Exit");
            String opt = "";
            String name, mobile;
            Scanner s = new Scanner(System.in);
            while (opt != "3") {
                System.out.println("enter your option(1,2,3)");
                opt = s.next();
                switch (opt) {
                    case "1":
                        System.out.println("enter name");
                        name = s.next();
                        if (ht.containsKey(name)) {
                            System.out.println("Mobile is" + ht.get(name));
                        }

                        else {
                            System.out.println("Not Found");
                        }
                        break;
                    case "2":
                        System.out.println("Enter mobile");
                        mobile = s.next();
                        if (ht.containsValue(mobile)) {
                            for (Map.Entry e : ht.entrySet()) {
                                if (mobile.equals(e.getValue())) {
                                    System.out.println("Name is" + e.getKey());
                                }
                            }
                        } else {
                            System.out.println("Not FOund");
                        }
                        break;
                    case "3":
                        opt = "3";
                        System.out.println("Menu Successfully exited");
                        break;
                    default:
                        System.out.println("Choose option between 1 and 3");
                        break;
                }
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }
}
