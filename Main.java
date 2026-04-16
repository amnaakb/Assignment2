import java.util.*;

public class Main {

    public static void main(String[] args) {

        int[] arr = {3, 7, 2, 9, 5};
        System.out.println("Max: " + findMax(arr));

        // linked list test
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);

        System.out.println("Nodes: " + countNodes(head));

        stackExample();
        queueExample();

        System.out.println("Count of e: " + countChar("hello", 'e'));

        heapExample();
    }


    // Task 1
    // find max
    public static int findMax(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }


    // Task 2
    // linked list
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int v) {
            val = v;
        }
    }

    public static int countNodes(ListNode head) {
        int c = 0;

        while (head != null) {
            c++;
            head = head.next;
        }

        return c;
    }


    // Task 3
    // stack
    public static void stackExample() {
        Stack<Integer> st = new Stack<>();

        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);

        System.out.println("Stack:");

        while (!st.isEmpty()) {
            System.out.println(st.pop());
        }
    }


    // Task 4
    // queue
    public static void queueExample() {
        Queue<Integer> q = new LinkedList<>();

        q.add(10);
        q.add(20);
        q.add(30);

        System.out.println("Front: " + q.peek());
    }


    // Task 5
    // count char
    public static int countChar(String str, char t) {
        HashMap<Character, Integer> m = new HashMap<>();

        for (char ch : str.toCharArray()) {
            if (m.containsKey(ch)) {
                m.put(ch, m.get(ch) + 1);
            } else {
                m.put(ch, 1);
            }
        }

        if (m.containsKey(t)) {
            return m.get(t);
        }

        return 0;
    }


    // Task 6
    // bst insert
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int v) {
            val = v;
        }
    }

    public static TreeNode insertBST(TreeNode root, int val) {

        if (root == null) {
            return new TreeNode(val);
        }

        if (val < root.val) {
            root.left = insertBST(root.left, val);
        } else {
            root.right = insertBST(root.right, val);
        }

        return root;
    }


    // Task 7
    // heap
    public static void heapExample() {
        PriorityQueue<Integer> h = new PriorityQueue<>();

        h.add(10);
        h.add(20);
        h.add(5);

        System.out.println("Heap: " + h);
    }
}