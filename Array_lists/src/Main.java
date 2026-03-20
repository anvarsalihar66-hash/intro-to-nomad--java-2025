import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        CustomArrayList list = new CustomArrayList();

        list.add(10);
        list.add(3);
        list.add(54);
        list.add(1);
        list.add(22);

        System.out.println("Оригинал: " + list);

        list.sort();
        System.out.println("По возрастанию: " + list);

        list.sort((a, b) -> b - a);
        System.out.println("По убыванию: " + list);
    }
}
