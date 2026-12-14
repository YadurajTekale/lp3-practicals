import java.util.Arrays;

class Item {
    int value, weight;
    double ratio;

    Item(int value, int weight) {
        this.value = value;
        this.weight = weight;
        this.ratio = (double) value / weight;   // value per 1 kg
    }
}

public class FractionalKnapsack {
    public static void main(String[] args) {
        Item[] items = { new Item(60, 10), new Item(100, 20), new Item(120, 30) };
        int capacity = 50;

        // greedy: best ratio first
        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));

        double total = 0;
        for (Item it : items) {
            if (capacity >= it.weight) {        // fits fully
                total += it.value;
                capacity -= it.weight;
            } else {                            // take a part and stop
                total += it.ratio * capacity;
                break;
            }
        }
        System.out.println("Maximum value = " + total);
    }
}
