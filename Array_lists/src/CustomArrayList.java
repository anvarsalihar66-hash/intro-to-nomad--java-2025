import java.util.Comparator;

public class CustomArrayList {
    private int[] arr;
    private int index;
    private int size;

    public CustomArrayList() {
        size = 4;
        arr = new int[size];
        index = 0;
    }

    public void add(Integer value) {
        if (index >= size) {
            grow();
        }
        arr[index] = value;
        index++;
    }

    private void grow() {
        size = size * 2;
        int[] newArr = new int[size];
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }
        arr = newArr;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < index; i++) {
            sb.append(arr[i]).append(i == index - 1 ? "" : ", ");
        }
        return sb.append("]").toString();
    }

    public void sort() {
        sort(Integer::compare);
    }

    public void sort(Comparator<Integer> comparator) {
        for (int i = 0; i < index - 1; i++) {
            for (int j = 0; j < index - i - 1; j++) {
                if (comparator.compare(arr[j], arr[j + 1]) > 0) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}