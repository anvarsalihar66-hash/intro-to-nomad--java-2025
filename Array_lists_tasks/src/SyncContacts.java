import java.util.ArrayList;
import java.util.Collections;

public class SyncContacts {
    public static void main(String[] args) {
        ArrayList<String> phone = new ArrayList<>();
        phone.add("Даниэль");
        phone.add("Сахиб");

        ArrayList<String> sim = new ArrayList<>();
        sim.add("Сахиб");
        sim.add("Ислам");

        ArrayList<String> allContacts = new ArrayList<>();

        allContacts.addAll(phone);

        for (String name : sim) {
            if (!allContacts.contains(name)) {
                allContacts.add(name);
            }
        }

        Collections.sort(allContacts);
        System.out.println("Общий список: " + allContacts);
    }
}