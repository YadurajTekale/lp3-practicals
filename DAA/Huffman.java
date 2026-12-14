import java.util.PriorityQueue;

class Node {
    char ch;
    int freq;
    Node left, right;

    Node(char ch, int freq, Node left, Node right) {
        this.ch = ch;
        this.freq = freq;
        this.left = left;
        this.right = right;
    }
}

public class Huffman {
    static void printCodes(Node root, String code) {
        if (root == null) return;
        if (root.left == null && root.right == null) {   // leaf = a real character
            System.out.println(root.ch + " : " + code);
            return;
        }
        printCodes(root.left, code + "0");
        printCodes(root.right, code + "1");
    }

    public static void main(String[] args) {
        char[] chars = {'a', 'b', 'c', 'd', 'e', 'f'};
        int[] freq = {5, 9, 12, 13, 16, 45};

        // min-heap on frequency
        PriorityQueue<Node> pq = new PriorityQueue<>((x, y) -> x.freq - y.freq);
        for (int i = 0; i < chars.length; i++)
            pq.add(new Node(chars[i], freq[i], null, null));

        // greedy: always join the two smallest
        while (pq.size() > 1) {
            Node left = pq.poll();
            Node right = pq.poll();
            pq.add(new Node('-', left.freq + right.freq, left, right));
        }

        System.out.println("Huffman codes:");
        printCodes(pq.poll(), "");
    }
}
